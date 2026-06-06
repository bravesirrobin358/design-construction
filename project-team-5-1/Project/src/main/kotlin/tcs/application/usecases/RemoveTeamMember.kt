package tcs.application.usecases

import java.util.*

interface RemoveTeamMember {
    fun removeTeamMember(instructorId: UUID, teamId: UUID, memberId: UUID): Boolean
}