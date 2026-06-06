package tcs.infrastructure.configuration

import UserFacadeImpl
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import tcs.application.services.DomainEventEmitter
import tcs.application.services.EmailService
import tcs.domain.team.facade.TeamFacade
import tcs.domain.team.facade.implementation.TeamFacadeImpl
import tcs.domain.team.factories.TeamFactory
import tcs.domain.team.factories.TeamParametersFactory
import tcs.domain.team.repositories.TeamParametersRepository
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.facade.UserFacade
import tcs.domain.user.factories.UserFactory
import tcs.domain.user.repositories.StudentRepository
import tcs.domain.user.repositories.InstructorRepository
import tcs.domain.user.repositories.UserRepository

@Configuration
class FacadeBeanConfiguration {
    @Bean
    fun teamFacade(
        teamRepository: TeamRepository,
        teamFactory: TeamFactory,
        eventEmitter: DomainEventEmitter,
        studentRepository: StudentRepository,
        teamParametersFactory: TeamParametersFactory,
        teamParametersRepository: TeamParametersRepository
    ): TeamFacade {
        return TeamFacadeImpl(teamRepository, teamFactory, eventEmitter, studentRepository, teamParametersRepository, teamParametersFactory);
    }

    @Bean
    fun userFacade(
        userRepository: UserRepository,
        studentRepository: StudentRepository,
        instructorRepository: InstructorRepository,
        userFactory: UserFactory,
        eventEmitter: DomainEventEmitter, teamRepository: TeamRepository
    ): UserFacade {
        return UserFacadeImpl(userRepository, instructorRepository, studentRepository, userFactory, eventEmitter, teamRepository);
    }
}