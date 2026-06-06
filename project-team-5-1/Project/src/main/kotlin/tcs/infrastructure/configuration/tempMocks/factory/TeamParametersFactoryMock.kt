package tcs.infrastructure.configuration.tempMocks.factory

import tcs.application.dtos.queries.TeamParametersDto
import tcs.domain.team.entities.TeamParameters
import tcs.domain.team.factories.TeamParametersFactory

class TeamParametersFactoryMock: TeamParametersFactory {
    override fun createTeamParam(teamParam: TeamParametersDto): TeamParameters {
        return TeamParameters(
            teamParam.id,
            teamParam.minTeamSize,
            teamParam.maxTeamSize,
            teamParam.teamFormationDeadline,
        )
    }
}