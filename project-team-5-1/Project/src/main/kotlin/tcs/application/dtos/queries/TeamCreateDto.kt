package tcs.application.dtos.queries
import java.util.*

data class TeamCreateDto(
        val id: UUID,
        val name: String,
        val liaisonId: UUID,
        val complete: Boolean,
        val courseCode: String,
);