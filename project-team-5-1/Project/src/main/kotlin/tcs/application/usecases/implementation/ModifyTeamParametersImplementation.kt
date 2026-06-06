package tcs.application.usecases.implementation

import tcs.application.dtos.queries.TeamParametersDto
import tcs.application.usecases.ModifyTeamParameters
import tcs.domain.team.facade.TeamFacade
import java.util.*

class ModifyTeamParametersImplementation(
    private val teamFacade: TeamFacade
) : ModifyTeamParameters {
    override fun modifyTeamParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean {
        val success = teamFacade.modifyParameters(instructorId, teamParameters);
        return success;
    }
}