package tcs.domain.team.factories.implementation

import tcs.infrastructure.configuration.tempMocks.factory.Utils
import tcs.application.dtos.queries.TeamCreateDto
import tcs.domain.team.entities.Team
import tcs.domain.team.entities.valueObjects.Liaison
import tcs.domain.team.entities.valueObjects.TeamMembers
import tcs.domain.team.factories.TeamFactory
import java.util.*

class TeamFactoryImpl : TeamFactory {
    override fun createTeam(teamInfo: TeamCreateDto): Team {
        return Team(
            teamInfo.id,
            teamInfo.name,
            Date(),
            false,
            teamInfo.courseCode,
            TeamMembers(),
            TeamMembers(),
            Liaison(teamInfo.liaisonId)
        )
    }
}