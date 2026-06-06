package tcs.domain.team.events
import java.util.*
import tcs.domain.common.DomainEvent

class TeamCreatedEvent(
    val id: UUID,
    val occuredOn: Date,
) : DomainEvent {
}