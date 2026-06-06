package tcs.domain.user.events

import tcs.domain.common.DomainEvent
import tcs.domain.user.entities.User
import java.util.*


class InstructorUpdatedEvent(
    val instructorId: UUID,
    val user: User,
    val occuredOn: Date
) : DomainEvent {
}