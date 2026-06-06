package tcs.contracts.testStubs.repositories

import tcs.domain.team.entities.TeamParameters
import tcs.domain.team.repositories.TeamParametersRepository
import java.util.*
import kotlin.collections.HashMap

class TeamParametersRepositoryStub: TeamParametersRepository {
    private val teamParameters: MutableMap<UUID, TeamParameters> = HashMap()

    override fun save(teamParams: TeamParameters) {
        teamParameters[teamParams.id] = teamParams
    }

    override fun findById(id: UUID): TeamParameters? = teamParameters[id]
}