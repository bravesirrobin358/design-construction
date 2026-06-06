package tcs.application.usecases
import java.util.*

interface AddTeamMember {
    fun addTeamMember(instructorId: UUID, teamId: UUID, userId: UUID): Boolean
}