package tcs.application.usecases

import java.util.*

interface JoinTeam {
    fun joinTeam(teamId: UUID, userId: UUID): Boolean
}