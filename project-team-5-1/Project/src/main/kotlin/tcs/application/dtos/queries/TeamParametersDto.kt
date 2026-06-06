package tcs.application.dtos.queries

import java.time.LocalDateTime
import java.util.*

data class TeamParametersDto(
    val id: UUID,
    val minTeamSize: Int,
    val maxTeamSize: Int,
    val teamFormationDeadline: LocalDateTime,

);