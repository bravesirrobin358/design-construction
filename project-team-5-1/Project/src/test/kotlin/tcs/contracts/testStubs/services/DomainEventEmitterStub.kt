package tcs.contracts.testStubs.services

import tcs.application.services.DomainEventEmitter
import tcs.domain.common.DomainEvent

class DomainEventEmitterStub : DomainEventEmitter  {
    override fun emit(event: DomainEvent) {
        println("emitted event");
    }
}