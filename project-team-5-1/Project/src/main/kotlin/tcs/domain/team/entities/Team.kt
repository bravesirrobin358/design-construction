package tcs.domain.team.entities

import tcs.domain.team.entities.valueObjects.TeamMembers
import tcs.domain.team.entities.valueObjects.Liaison
import tcs.application.dtos.queries.TeamParametersDto
import tcs.domain.team.repositories.TeamParametersRepository
import java.util.*

class Team (
    val id: UUID,
    val name: String,
    val dateOfCreation: Date,
    var isComplete: Boolean,
    val courseCode: String,
    val teamMembers: TeamMembers,
    val candidateMembers: TeamMembers,
    var liaison: Liaison,
) {

    fun addMember(userId: UUID): Boolean {
            if (teamMembers.getMembers().contains(userId)) {
                return false
            } else {
                teamMembers.addMember(userId)
                return true
            }
    }

    fun removeMember(userId: UUID): Boolean {
        if (teamMembers.getMembers().contains(userId)) {
            teamMembers.removeMember(userId)
            return true
        } else {
            return false
        }
    }

    fun completeTeam() {
        isComplete = true
    }

    fun getMembers(): List<UUID> {
        return teamMembers.getMembers()
    }

    fun assignLiaison(userId: UUID): Boolean {
        if (teamMembers.getMembers().contains(userId)) {
            liaison = Liaison(userId)
            return true
        } else {
            return false
        }
    }

    fun getCandidates(): List<UUID> {
        return candidateMembers.getMembers()
    }

}