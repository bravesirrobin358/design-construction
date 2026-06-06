package tcs.infrastructure.configuration

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import tcs.domain.team.factories.TeamFactory
import tcs.domain.team.factories.TeamParametersFactory
import tcs.domain.user.factories.UserFactory
import tcs.domain.user.factories.UserFactoryImpl
import tcs.infrastructure.configuration.tempMocks.factory.TeamFactoryMock
import tcs.infrastructure.configuration.tempMocks.factory.TeamParametersFactoryMock

@Configuration
class FactoryBeanConfiguration {
    // TODO: replace this with implementations
    @Bean
    fun teamFactory(): TeamFactory {
        return TeamFactoryMock()
    }

    @Bean
    fun userFactory(): UserFactory {
        return UserFactoryImpl()
    }

    @Bean
    fun teamParametersFactory(): TeamParametersFactory {
        return TeamParametersFactoryMock()
    }
}