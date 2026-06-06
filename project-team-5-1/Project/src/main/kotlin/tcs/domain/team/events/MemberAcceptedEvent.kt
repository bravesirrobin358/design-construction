package tcs.domain.team.events

import tcs.domain.common.DomainEvent
import java.util.*

class MemberAcceptedEvent(
    val teamId: UUID,
    val occuredOn: Date,
    val userId: UUID
) : DomainEvent{
}