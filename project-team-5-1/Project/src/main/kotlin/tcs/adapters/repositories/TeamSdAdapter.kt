package tcs.adapters.repositories

import org.springframework.stereotype.Component
import tcs.adapters.repositories.converters.TeamSdConverter
import tcs.domain.team.entities.Team
import tcs.domain.team.repositories.TeamRepository
import tcs.infrastructure.springdata.dao.TeamSdRepository
import java.util.*

@Component
class TeamSdAdapter(
    private val converter: TeamSdConverter,
    private val repo: TeamSdRepository

    ): TeamRepository {
    override fun save(team: Team) {
        val entity = converter.convertToSd(team)
        repo.save(entity).block()
    }

    override fun findById(teamId: UUID): Team? {
        val entity = repo.findById(teamId.toString()).block()
        return entity?.let { converter.convertToModel(it) }
    }

    override fun existsByName(teamName: String, courseCode: String): Boolean {
        return repo
            .findAll()
            .any { it.name == teamName && it.courseCode == courseCode }
            .block() ?: false
    }
}