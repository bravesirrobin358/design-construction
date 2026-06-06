package tcs.application.usecases.implementation

import tcs.application.services.EmailService
import tcs.application.usecases.ChangeLiaison
import tcs.domain.team.facade.TeamFacade
import tcs.domain.user.facade.UserFacade
import java.util.*

class ChangeLiaisonImplementation(
    private val teamFacade: TeamFacade,
    private var emailService: EmailService,
    private val studentFacade: UserFacade
) : ChangeLiaison {
    override fun changeLiaison(teamId: UUID, userId: UUID): Boolean {
        val success = teamFacade.assignLiaison(teamId, userId);
        return success;
    }
}