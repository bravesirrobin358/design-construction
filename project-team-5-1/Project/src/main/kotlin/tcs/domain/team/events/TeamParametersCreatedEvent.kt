package tcs.domain.team.events
import tcs.domain.common.DomainEvent
import tcs.application.dtos.queries.TeamParametersDto
import java.util.*

class TeamParameterCreatedEvent(
    val Instructorid: UUID,
    val TeamId: UUID,
    val occuredOn: Date,
    val teamParameters: TeamParametersDto
) : DomainEvent {
}