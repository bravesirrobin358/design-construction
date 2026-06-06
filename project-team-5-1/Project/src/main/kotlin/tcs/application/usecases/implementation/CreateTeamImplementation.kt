package tcs.application.usecases.implementation

import tcs.application.dtos.queries.TeamCreateDto
import tcs.application.usecases.CreateTeam
import tcs.domain.team.facade.TeamFacade

class CreateTeamImplementation (
    val teamFacade: TeamFacade
) : CreateTeam {
    override fun createTeam(teamInfo: TeamCreateDto): Boolean {
        val team = teamFacade.createTeam(teamInfo)
        return team != null
    }
}