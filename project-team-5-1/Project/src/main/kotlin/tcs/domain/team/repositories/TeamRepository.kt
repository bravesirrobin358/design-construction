package tcs.domain.team.repositories
import tcs.domain.team.entities.Team
import java.util.*

interface TeamRepository {
    fun save(team: Team)
    fun findById(teamId: UUID): Team?
    fun existsByName(teamName: String, courseCode: String): Boolean
}