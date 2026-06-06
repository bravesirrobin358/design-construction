package tcs.application.usecases

import java.util.*

interface ChangeLiaison {
    fun changeLiaison(teamId: UUID, userId: UUID): Boolean
}