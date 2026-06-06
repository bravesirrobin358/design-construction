package tcs.infrastructure.controller.data

data class RegisterUserParametersRequest (
    val firstName: String,
    val givenName: String,
    val schoolId: String,
    val role: String,
)