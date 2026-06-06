package tcs.domain.user.events

import tcs.domain.common.DomainEvent
import java.util.*

class UserCreatedEvent(
    val userId: UUID,
    val occuredOn: Date
) : DomainEvent {
}