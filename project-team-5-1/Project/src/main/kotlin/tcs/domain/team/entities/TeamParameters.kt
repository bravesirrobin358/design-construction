package tcs.domain.team.entities
import java.time.LocalDateTime
import tcs.application.dtos.queries.TeamParametersDto
import java.util.*

class TeamParameters(
    var id: UUID,
    var minTeamSize: Int,
    var maxTeamSize: Int,
    var teamFormationDeadline: LocalDateTime,
){
    fun isTeamSizeValid(teamSize: Int): Boolean {
        return teamSize in minTeamSize..maxTeamSize
    }

    fun modifyTeamParameters(newTeamParameters: TeamParametersDto) {
        minTeamSize = newTeamParameters.minTeamSize
        maxTeamSize = newTeamParameters.maxTeamSize
        teamFormationDeadline = newTeamParameters.teamFormationDeadline
        id = newTeamParameters.id
    }

    fun setTeamParameters(newteamParameters: TeamParametersDto){
        minTeamSize = newteamParameters.minTeamSize
        maxTeamSize = newteamParameters.maxTeamSize
        teamFormationDeadline = newteamParameters.teamFormationDeadline
        id = newteamParameters.id
    }
}