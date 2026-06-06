package tcs.contracts.testStubs.factories


import tcs.application.dtos.queries.TeamParametersDto
import tcs.domain.team.entities.TeamParameters
import tcs.domain.team.factories.TeamParametersFactory
import tcs.infrastructure.configuration.tempMocks.factory.Utils

class TeamParametersFactoryStub: TeamParametersFactory {
    override fun createTeamParam(teamParam: TeamParametersDto): TeamParameters {
        return TeamParameters(
            teamParam.id,
            teamParam.minTeamSize,
            teamParam.maxTeamSize,
            teamParam.teamFormationDeadline,

        )
    }
}