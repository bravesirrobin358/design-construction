package tcs.domain.team.entities.valueObjects

import java.util.UUID

class TeamMembers(
    private val members: MutableList<UUID> = mutableListOf()
) {
    fun addMember(userId: UUID) {
        members.add(userId)
    }

    fun removeMember(userId: UUID) {
        members.remove(userId)
    }

    fun getMembers(): List<UUID> {
        return members
    }
}