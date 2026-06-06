package tcs.domain.team.events

import tcs.domain.common.DomainEvent
import java.util.Date
import java.util.UUID


class LiaisonAssignedEvent(
    val teamId: UUID,
    val liaisonId: UUID,
    val occuredOn: Date
) : DomainEvent {
}