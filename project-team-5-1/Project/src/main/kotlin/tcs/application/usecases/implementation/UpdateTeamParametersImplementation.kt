package tcs.application.usecases.implementation

import tcs.application.dtos.queries.TeamParametersDto
import tcs.application.usecases.UpdateTeamParameters
import tcs.domain.team.facade.TeamFacade
import java.util.*

class UpdateTeamParametersImplementation(
    private val teamFacade: TeamFacade
) : UpdateTeamParameters {
    override fun updateTeamParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean {
        val success = teamFacade.updateParameters(instructorId, teamParameters)
        return success
    }

}