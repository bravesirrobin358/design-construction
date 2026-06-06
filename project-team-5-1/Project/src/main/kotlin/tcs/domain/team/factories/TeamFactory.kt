package tcs.domain.team.factories
import tcs.domain.team.entities.Team
import tcs.application.dtos.queries.TeamCreateDto

interface TeamFactory {
    fun createTeam(teamInfo: TeamCreateDto): Team
}