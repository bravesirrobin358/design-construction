package tcs.application.usecases

import tcs.application.dtos.queries.TeamCreateDto
import java.util.*

interface CreateTeam {
    fun createTeam(teamInfo: TeamCreateDto): Boolean
}