package tcs.infrastructure.controller.data

import java.time.LocalDateTime

data class TeamParameterResponse(
    val minTeamSize: Int,
    val maxTeamSize: Int,
    val teamFormationDeadline: LocalDateTime,
)
