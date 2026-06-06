package tcs.domain.user.events

import tcs.domain.common.DomainEvent
import java.util.*

class InstructorAssignedEvent(
    val courseId: String,
    val instructorId: UUID,
    val occuredOn: Date
) : DomainEvent {
}