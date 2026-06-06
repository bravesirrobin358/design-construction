package tcs.infrastructure.configuration

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import tcs.adapters.services.implementation.application.EmailServiceAdapter
import tcs.application.services.DomainEventEmitter
import tcs.application.services.EmailService
import tcs.contracts.testStubs.services.DomainEventEmitterMock
import tcs.contracts.testStubs.services.EmailServiceMock
import tcs.infrastructure.service.EmailProvider

// TODO: replace this with implementations
@Configuration
class ServiceBeanConfiguration {

    @Bean
    fun domainEventEmitter(): DomainEventEmitter {
        return DomainEventEmitterMock()
    }

}