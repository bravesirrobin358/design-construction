package tcs.contracts.testStubs.factories

import tcs.application.dtos.queries.TeamCreateDto
import tcs.contracts.Utils
import tcs.domain.team.entities.Team
import tcs.domain.team.entities.valueObjects.Liaison
import tcs.domain.team.entities.valueObjects.TeamMembers
import tcs.domain.team.factories.TeamFactory
import java.util.*

class TeamFactoryStub : TeamFactory {
    override fun createTeam(teamInfo: TeamCreateDto): Team {
        return Team(
            UUID.randomUUID(),
            teamInfo.name,
            Date(),
            false,
            teamInfo.courseCode,
            TeamMembers(),
            TeamMembers(),
            Liaison(teamInfo.liaisonId),
        )
    }
}