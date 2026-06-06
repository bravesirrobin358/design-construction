package tcs.application.usecases.implementation

import tcs.application.services.EmailService
import tcs.application.usecases.JoinTeam
import tcs.domain.team.facade.TeamFacade
import tcs.domain.user.facade.UserFacade
import java.util.*

class JoinTeamImplementation(
    private val teamFacade: TeamFacade,
) : JoinTeam {
    override fun joinTeam(teamId: UUID, userId: UUID): Boolean {
        if (teamFacade.getCandidates(teamId).contains(userId)) {
            return false
        }
        return teamFacade.addCandidate(teamId,userId)
    }
}