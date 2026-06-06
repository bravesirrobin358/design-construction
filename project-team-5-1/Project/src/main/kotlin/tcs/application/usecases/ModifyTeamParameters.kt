package tcs.application.usecases

import tcs.application.dtos.queries.TeamParametersDto
import java.util.*

interface ModifyTeamParameters{
    fun modifyTeamParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean
}