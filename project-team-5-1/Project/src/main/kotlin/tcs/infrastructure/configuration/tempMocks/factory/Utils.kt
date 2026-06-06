package tcs.infrastructure.configuration.tempMocks.factory

import tcs.application.dtos.queries.TeamMemberDto
import tcs.application.dtos.queries.TeamParametersDto
import tcs.domain.team.entities.TeamParameters
import java.time.LocalDateTime
import java.util.*

object Utils {
    val genericTeamParam = TeamParameters(
        UUID.randomUUID(),
        1,
        5,
        LocalDateTime.now().plusDays(7),
    )

    val genericTeamParamDto = TeamParametersDto(
        genericTeamParam.id,
        genericTeamParam.minTeamSize,
        genericTeamParam.maxTeamSize,
        genericTeamParam.teamFormationDeadline,

    )

    val defaultCourse = "SEG3102"

    val teamMemberDto = TeamMemberDto("1", "2", "u","3", "email@email.com", UUID.randomUUID())
}