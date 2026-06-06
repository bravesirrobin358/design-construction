package tcs.application.usecases

import tcs.application.dtos.queries.TeamParametersDto
import java.util.*

interface CreateTeamParameters {
    fun createTeamParameters(instructorId: UUID, teamParameters: TeamParametersDto): Boolean

}