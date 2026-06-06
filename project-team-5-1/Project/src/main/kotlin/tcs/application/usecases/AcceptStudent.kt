package tcs.application.usecases
import java.util.*

interface AcceptStudent {
    fun acceptStudent(liaisonId: UUID, teamId: UUID, userId: UUID): Boolean
}