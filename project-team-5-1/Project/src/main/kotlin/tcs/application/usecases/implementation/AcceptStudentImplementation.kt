package tcs.application.usecases.implementation

import tcs.application.services.EmailService
import tcs.application.usecases.AcceptStudent
import tcs.domain.team.facade.TeamFacade
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.repositories.StudentRepository
import tcs.domain.user.facade.UserFacade
import java.util.*

class AcceptStudentImplementation(
    private val teamFacade: TeamFacade,
    private var emailService: EmailService,
    private val studentFacade: UserFacade,
    private val teamRepository: TeamRepository
) : AcceptStudent {
    override fun acceptStudent(liaisonId: UUID, teamId: UUID, userId: UUID): Boolean {
        val teamCanAdd = teamFacade.canAddMember(teamId)
        if (!teamCanAdd || !teamFacade.getCandidates(teamId).contains(userId)) {
            return false}

        val success = teamFacade.addMember(liaisonId, teamId, userId);

        val addr = studentFacade.getUserEmailAddress(userId)
        if (success && addr != null) {
            emailService.sendStudentAddedToTeam(addr, teamRepository.findById(teamId)!!.name, teamRepository.findById(teamId)!!.courseCode)
        }
        if (success) {
            teamFacade.removeCandidate(teamId, userId)
            studentFacade.addTeamToUser(userId, teamId)
        }
        return success;
    }
}