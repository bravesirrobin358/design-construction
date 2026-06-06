package tcs.infrastructure.controller.data

import tcs.infrastructure.springdata.entities.team.TeamParametersSdEntity
import java.util.*
import kotlin.collections.ArrayList

data class TeamResponse (
    val id: String,
    val name: String,
    val dateOfCreation: Date,
    var isComplete: Boolean,
    val courseCode: String ,
    val teamMembers: List<String>,
    val candidateMembers: List<String>,
    val liaison: String,
    val teamParameters: TeamParameterResponse,
)