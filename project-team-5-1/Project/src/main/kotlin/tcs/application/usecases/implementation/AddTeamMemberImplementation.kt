package tcs.application.usecases.implementation

import tcs.application.services.EmailService
import tcs.application.usecases.AddTeamMember
import tcs.domain.team.facade.TeamFacade
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.facade.UserFacade
import java.util.*

class AddTeamMemberImplementation(
    private val teamFacade: TeamFacade,
    private var emailService: EmailService,
    private val studentFacade: UserFacade,
    private val teamRepository: TeamRepository
) : AddTeamMember {
    override fun addTeamMember(instructorId: UUID, teamId: UUID, userId: UUID): Boolean {
        val teamCanAdd = teamFacade.canAddMember(teamId)
        if (!teamCanAdd) {return false}
        teamFacade.removeCandidate(userId, teamId)
        val success = teamFacade.addMember(instructorId, teamId, userId);
        val addr = studentFacade.getUserEmailAddress(userId)

        if (success && addr != null) {
            emailService.sendStudentAddedToTeam(addr, teamRepository.findById(teamId)!!.name, teamRepository.findById(teamId)!!.courseCode)
        }
        if (success) {studentFacade.addTeamToUser(userId, teamId)}
        return success;
    }
}