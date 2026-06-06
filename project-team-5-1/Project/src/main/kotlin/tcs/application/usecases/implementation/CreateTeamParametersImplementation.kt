package tcs.application.usecases.implementation

import tcs.application.dtos.queries.TeamParametersDto
import tcs.application.usecases.CreateTeamParameters
import tcs.application.usecases.JoinTeam
import tcs.domain.team.facade.TeamFacade
import java.util.*

class CreateTeamParametersImplementation(
    private val teamFacade: TeamFacade
) : CreateTeamParameters {
    override fun createTeamParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean {
        val success = teamFacade.createTeamParam(instructorId, teamParameters);
        return success;
    }
}