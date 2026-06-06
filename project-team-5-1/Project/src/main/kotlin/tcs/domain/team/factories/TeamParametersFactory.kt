package tcs.domain.team.factories

import tcs.application.dtos.queries.TeamParametersDto
import tcs.domain.team.entities.TeamParameters

interface TeamParametersFactory {
    fun createTeamParam(teamParam: TeamParametersDto): TeamParameters
}