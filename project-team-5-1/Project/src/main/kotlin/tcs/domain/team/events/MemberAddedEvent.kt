package tcs.domain.team.events
import java.util.*
import tcs.domain.common.DomainEvent

class MemberAddedEvent(
    val instructorId: UUID,
    val teamId: UUID,
    val occuredOn: Date,
    val userId: UUID
): DomainEvent {
}