package tcs.application.dtos.queries

import java.util.*

data class UserRegisterDto(
    val id: UUID,
    val firstName: String?,
    val givenName: String?,
    val email: String?,
    val role: String,
    val schoolId: String = "",
);