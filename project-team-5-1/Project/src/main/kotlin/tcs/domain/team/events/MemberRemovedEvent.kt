package tcs.domain.team.events

import tcs.domain.common.DomainEvent
import java.util.*

class MemberRemovedEvent(
    val instructorId: UUID,
    val id: UUID,
    val occuredOn: Date,
    val userId: UUID,
): DomainEvent {
}