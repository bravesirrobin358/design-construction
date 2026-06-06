package tcs.application.usecases

import tcs.application.dtos.queries.TeamParametersDto
import java.util.*

interface UpdateTeamParameters{
    fun updateTeamParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean
}
