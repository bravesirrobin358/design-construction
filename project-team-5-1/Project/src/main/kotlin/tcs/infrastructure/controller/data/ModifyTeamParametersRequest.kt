package tcs.infrastructure.controller.data


data class ModifyTeamParametersRequest(
    val teamParametersId: String,
    val minTeamSize: Int,
    val maxTeamSize: Int,
    // format: "yyyy-MM-dd"
    val teamFormationDeadLine: String
)
