package tcs.application.dtos.queries
import java.util.*

data class TeamMemberDto (
        val studentNumber: String,
        val name: String,
        val program: String,
        val section: String,
        val email: String,
        val userId: UUID,
);