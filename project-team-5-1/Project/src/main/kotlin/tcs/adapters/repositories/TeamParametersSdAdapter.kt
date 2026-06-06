package tcs.adapters.repositories

import org.springframework.stereotype.Component
import tcs.adapters.repositories.converters.TeamParametersSdConverter
import tcs.domain.team.entities.Team
import tcs.domain.team.entities.TeamParameters
import tcs.domain.team.repositories.TeamParametersRepository
import tcs.infrastructure.springdata.dao.TeamParametersSdRepository
import java.util.*

@Component
class TeamParametersSdAdapter(
    private val repo: TeamParametersSdRepository,
    private val converter: TeamParametersSdConverter
): TeamParametersRepository {
    override fun save(teamParams: TeamParameters) {
        val teamParamsSd = converter.convertToSd(teamParams)
        repo.save(teamParamsSd).block()
    }

    override fun findById(id: UUID): TeamParameters? {
        return repo
            .findById(id.toString())
            .map { converter.convertToModel(it) }
            .block()
    }
}