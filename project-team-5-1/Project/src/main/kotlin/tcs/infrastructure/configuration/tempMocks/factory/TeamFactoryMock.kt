package tcs.infrastructure.configuration.tempMocks.factory

import tcs.application.dtos.queries.TeamCreateDto
import tcs.domain.team.entities.Team
import tcs.domain.team.entities.valueObjects.Liaison
import tcs.domain.team.entities.valueObjects.TeamMembers
import tcs.domain.team.factories.TeamFactory
import java.util.*

class TeamFactoryMock : TeamFactory {
    override fun createTeam(teamInfo: TeamCreateDto): Team {
        return Team(
            UUID.randomUUID(),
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