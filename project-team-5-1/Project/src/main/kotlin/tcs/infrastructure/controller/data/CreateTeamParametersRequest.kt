package tcs.infrastructure.controller.data

data class CreateTeamParametersRequest (
    val minTeamSize: Int,
    val maxTeamSize: Int,
    // format: "yyyy-MM-dd"
    val teamFormationDeadLine: String,
    val teamParametersId: String
)