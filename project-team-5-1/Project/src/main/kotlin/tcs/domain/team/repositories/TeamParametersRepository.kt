package tcs.domain.team.repositories

import tcs.domain.team.entities.Team
import tcs.domain.team.entities.TeamParameters
import java.util.*

interface TeamParametersRepository {
    fun save(teamParams: TeamParameters)
    fun findById(id: UUID): TeamParameters?
}