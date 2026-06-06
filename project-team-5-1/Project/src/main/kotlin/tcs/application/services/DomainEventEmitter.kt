package tcs.application.services

import tcs.domain.common.DomainEvent

interface DomainEventEmitter {
    fun emit(event: DomainEvent)
}