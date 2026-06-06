package tcs.domain.team.facade
import tcs.domain.team.entities.Team
import tcs.application.dtos.queries.TeamCreateDto
import tcs.application.dtos.queries.TeamParametersDto
import java.util.*

interface TeamFacade {
    fun addMember(instructorId: UUID, teamId: UUID, userId: UUID): Boolean
    fun addMember(teamId: UUID, userId: UUID): Boolean
    fun getMembers(teamId: UUID): List<UUID>
    fun createTeam(team: TeamCreateDto): Team
    fun assignLiaison(teamId: UUID, liaisonId: UUID): Boolean
    fun removeMember(instructorId: UUID, teamId: UUID, userId: UUID): Boolean
    fun removeMember(teamId: UUID, userId: UUID): Boolean
    fun completeTeam(teamId: UUID): Boolean
    fun modifyParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean
    fun updateParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean
    fun createTeamParam(instructorId: UUID, teamParameters: TeamParametersDto): Boolean
    fun canAddMember(teamId: UUID): Boolean
    fun addCandidate(teamId: UUID, candidateId: UUID): Boolean
    fun removeCandidate(teamId: UUID, candidateId: UUID): Boolean
    fun getCandidates(teamId: UUID): List<UUID>
}
