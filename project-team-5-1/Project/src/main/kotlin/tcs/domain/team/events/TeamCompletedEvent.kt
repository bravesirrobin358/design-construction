package tcs.domain.team.events
import java.util.*
import tcs.domain.common.DomainEvent

class TeamCompeletedEvent(
    val id: UUID,
    val occuredOn: Date,
    val userId: UUID,
) : DomainEvent {
}