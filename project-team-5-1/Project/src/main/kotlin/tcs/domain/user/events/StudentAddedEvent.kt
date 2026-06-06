package tcs.domain.user.events

import tcs.domain.common.DomainEvent
import java.util.*


class StudentAddedEvent(
    val studentId: UUID,
    val courseId: String,
    val occuredOn: Date
) : DomainEvent {
}