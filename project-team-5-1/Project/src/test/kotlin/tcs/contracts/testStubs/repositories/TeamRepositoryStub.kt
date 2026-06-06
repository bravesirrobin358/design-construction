package tcs.contracts.testStubs.repositories

import tcs.domain.team.entities.Team
import tcs.domain.team.repositories.TeamRepository
import java.util.UUID

class TeamRepositoryStub : TeamRepository {
    private val teams: MutableMap<UUID, Team> = HashMap()

    override fun save(team: Team) {
        teams[team.id] = team
    }

    override fun findById(teamId: UUID): Team? = teams[teamId]

    override fun existsByName(teamName: String, courseCode: String): Boolean = teams.values.any { it.name == teamName }
}