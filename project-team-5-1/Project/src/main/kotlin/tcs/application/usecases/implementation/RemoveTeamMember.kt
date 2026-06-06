package tcs.application.usecases.implementation

import tcs.application.services.EmailService
import tcs.application.usecases.RemoveTeamMember
import tcs.domain.team.facade.TeamFacade
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.facade.UserFacade
import java.util.*

class RemoveTeamMemberImplementation(
    private val teamFacade: TeamFacade,
    private var emailService: EmailService,
    private val studentFacade: UserFacade,
    private val teamRepository: TeamRepository
) : RemoveTeamMember {
    override fun removeTeamMember(instructorId: UUID, teamId: UUID, memberId: UUID): Boolean {
        val success = teamFacade.removeMember(instructorId, teamId, memberId)
        if (success) {
            studentFacade.removeTeamFromUser(memberId, teamId)
        }

        val addr = studentFacade.getUserEmailAddress(memberId)
        if (success && addr != null) {
            emailService.sendStudentRemovedFromTeam(addr, teamRepository.findById(teamId)!!.name, teamRepository.findById(teamId)!!.courseCode)
        }
        return success
    }
}