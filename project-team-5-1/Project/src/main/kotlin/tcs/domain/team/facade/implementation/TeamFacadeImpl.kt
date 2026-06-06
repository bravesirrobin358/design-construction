package tcs.domain.team.facade.implementation
import tcs.domain.team.entities.Team
import tcs.domain.team.facade.TeamFacade
import tcs.domain.team.factories.TeamFactory
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.repositories.StudentRepository

import tcs.application.services.DomainEventEmitter
import tcs.application.dtos.queries.TeamCreateDto
import tcs.application.dtos.queries.TeamParametersDto
import tcs.domain.team.events.*
import tcs.domain.team.factories.TeamParametersFactory
import tcs.domain.team.repositories.TeamParametersRepository


import java.util.*
import java.time.LocalDateTime
 
class TeamFacadeImpl(
    private val teamRepository: TeamRepository,
    private val teamFactory: TeamFactory,
    private val eventEmitter: DomainEventEmitter,
    private val studentRepository: StudentRepository,
    private val teamParametersRepository: TeamParametersRepository,
    private val teamParametersFactory: TeamParametersFactory
) : TeamFacade {

    override fun addMember(teamId: UUID, userId: UUID): Boolean {
        val team = teamRepository.findById(teamId)
        val user = studentRepository.findById(userId)
        if (team == null || user == null) {
            return false
        } else if (user.getTeamId(team.courseCode) != null) {
            return false
        } else {
            val success = team.addMember(userId)
            if (success) {
                user.addCourse(team.courseCode)
                studentRepository.save(user)
                teamRepository.save(team)
                eventEmitter.emit(MemberAcceptedEvent(teamId, Date(), userId))
            }
            return success
        }
    }

    override fun addCandidate(teamId: UUID, candidateId: UUID): Boolean {
        val team = teamRepository.findById(teamId)
        val user = studentRepository.findById(candidateId)
        if (team == null || user == null || user.getTeamId(team.courseCode) != null || team.candidateMembers.getMembers().contains(candidateId)) {return false}
        else { team.candidateMembers.addMember(candidateId)}
        teamRepository.save(team)
        return true
    }

    override fun removeCandidate(teamId: UUID, candidateId: UUID): Boolean {
        val team = teamRepository.findById(teamId)
        val user = studentRepository.findById(candidateId)
        if (team == null || user == null || !team.candidateMembers.getMembers().contains(candidateId)) {
            return false}
        else { team.candidateMembers.removeMember(candidateId)}
        teamRepository.save(team)
        return true
    }

    override fun canAddMember(teamId: UUID): Boolean {
        val team = teamRepository.findById(teamId)
        val currentTime = LocalDateTime.now()
        if (team == null) {
            return false
        }
        var teamParams = teamParametersRepository.findById(teamId)
        if (teamParams == null) {
            teamParams = teamParametersRepository.findById(UUID.nameUUIDFromBytes(team.courseCode.toByteArray(charset("UTF-8"))))
            if (teamParams == null || team.teamMembers.getMembers().size >= teamParams.maxTeamSize || teamParams.teamFormationDeadline < currentTime){
                return false
            }
        }
        return true
    }

    override fun addMember(instructorId: UUID, teamId: UUID, userId: UUID): Boolean {
        val user = studentRepository.findById(userId)
        val team = teamRepository.findById(teamId)

        if (user == null) {
            return false
        }
        if (team != null) {
            if (user.getTeamId(team.courseCode) != null) {

                return false
            } else {
                val success = team.addMember(userId)
                if (success) {
                    user.addTeam(team.courseCode, team)
                    studentRepository.save(user)
                    teamRepository.save(team)
                    eventEmitter.emit(MemberAddedEvent(instructorId, teamId, Date(), userId))
                }
                return success
            }
        }
        return false
    }

    override fun removeMember(instructorId: UUID, teamId: UUID, userId: UUID): Boolean {
        val user = studentRepository.findById(userId)
        val team = teamRepository.findById(teamId)
        if (team == null || user == null) {
            return false
        }
        if (team.liaison.userId == userId && team.getMembers().size != 1) {
                return false
        }
        val success = team.removeMember(userId)
        if (success) {
            user.team.remove(team.courseCode)
            user.removeCourse(team.courseCode)
            teamRepository.save(team)
            studentRepository.save(user)
            eventEmitter.emit(MemberRemovedEvent(instructorId, teamId, Date(), userId))
        }
        return success
    }

    override fun removeMember(teamId: UUID, userId: UUID): Boolean {
        val user = studentRepository.findById(userId)
        val team = teamRepository.findById(teamId)
        var teamParams = teamParametersRepository.findById(teamId)
        val currentTime = LocalDateTime.now()

        if (team == null || user == null) {
            return false
        }
        if (teamParams == null) {
            teamParams = teamParametersRepository.findById(UUID.nameUUIDFromBytes(team.courseCode.toByteArray(charset("UTF-8"))))
        }
        if (team.liaison.userId == userId && team.getMembers().size != 1 || teamParams == null || teamParams.teamFormationDeadline < currentTime) {
            return false
        }
        val success = team.removeMember(userId)
        if (success) {
            user.team.remove(team.courseCode)
            user.removeCourse(team.courseCode)
            teamRepository.save(team)
            studentRepository.save(user)
            eventEmitter.emit(MemberQuitEvent(teamId, Date(), userId))
        }
        return success
    }

    override fun getMembers(teamId: UUID): List<UUID> {
        val team = teamRepository.findById(teamId)
        if (team == null) {
            return emptyList()
        }
        return team.getMembers()
    }

    override fun getCandidates(teamId: UUID): List<UUID> {
        val team = teamRepository.findById(teamId)
        if (team == null) {
            return emptyList()
        }
        return team.getCandidates()
    }

    override fun assignLiaison(teamId: UUID, liaisonId: UUID): Boolean {
        val liaison = studentRepository.findById(liaisonId)
        val team = teamRepository.findById(teamId)
        if (team == null || liaison == null) {
            return false
        } else {
            val success = team.assignLiaison(liaisonId)
            teamRepository.save(team)
            if (success) {
                eventEmitter.emit(LiaisonAssignedEvent(teamId, liaisonId, Date()))
            }
            return success
        }
    }
    override fun createTeam(team: TeamCreateDto): Team {
        teamParametersRepository.findById(UUID.nameUUIDFromBytes(team.courseCode.toByteArray(charset("UTF-8"))))
            ?: throw IllegalArgumentException("Team parameters for this course do not exist")
        if (teamRepository.existsByName(team.name, team.courseCode)) {
            throw IllegalArgumentException("Team with name ${team.name} already exists")
        } else {
            val user = studentRepository.findById(team.liaisonId)
            if (user == null) {
                throw IllegalArgumentException("Liaison does not exist")
            } else {
                val newTeam = teamFactory.createTeam(team)
                newTeam.assignLiaison(team.liaisonId)
                user.team[team.courseCode] = team.id
                teamRepository.save(newTeam)
                studentRepository.save(user)
                eventEmitter.emit(TeamCreatedEvent(team.id, Date()))
                eventEmitter.emit(LiaisonAssignedEvent(team.id, team.liaisonId, Date()))
                return newTeam
            }
        }
        
    }

    override fun completeTeam(teamId: UUID): Boolean {
        val team = teamRepository.findById(teamId)
        if (team == null) {
            return false
        } else {
            team.completeTeam()
            teamRepository.save(team)
            return true
        }
    }

    override fun modifyParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean {
        val team = teamRepository.findById(teamParameters.id)
        if (teamParameters.maxTeamSize < teamParameters.minTeamSize || teamParameters.minTeamSize < 0) {
            return false
        } else if (teamParameters.teamFormationDeadline.isBefore(LocalDateTime.now())) {
                return false
        } else {
            if (team == null) {
                return false
            } else {
                val teamparams = teamParametersFactory.createTeamParam(teamParameters)
                teamParametersRepository.save(teamparams)
                eventEmitter.emit(TeamParameterUpdateEvent(instructorId, teamParameters.id, Date(), teamParameters))
                return true
            }
        }
    }

    override fun updateParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean {
        if (teamParameters.maxTeamSize < teamParameters.minTeamSize || teamParameters.minTeamSize < 0) {
            return false
        } else if (teamParameters.teamFormationDeadline.isBefore(LocalDateTime.now())) {
            return false
        } else {
                val teamparams = teamParametersFactory.createTeamParam(teamParameters)
                teamParametersRepository.save(teamparams)
                eventEmitter.emit(TeamParameterUpdateEvent(instructorId, teamParameters.id, Date(), teamParameters))
                return true
            }
        }


    override fun createTeamParam(instructorId: UUID, teamParameters: TeamParametersDto): Boolean {
        if (teamParameters.maxTeamSize < teamParameters.minTeamSize || teamParameters.minTeamSize < 0) {
            return false
        } else if (teamParameters.teamFormationDeadline.isBefore(LocalDateTime.now())) {
                return false
        } else {
                val teamparams = teamParametersFactory.createTeamParam(teamParameters)
                teamParametersRepository.save(teamparams)
                eventEmitter.emit(TeamParameterCreatedEvent(instructorId, teamParameters.id, Date(), teamParameters))
                return true
            }
        }

}