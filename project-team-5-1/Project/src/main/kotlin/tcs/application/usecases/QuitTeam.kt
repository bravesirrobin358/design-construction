package tcs.application.usecases

import java.util.*

interface QuitTeam {
    fun quitTeam(teamId: UUID, memberId: UUID): Boolean
}