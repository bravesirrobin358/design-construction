package tcs.infrastructure.configuration

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import tcs.application.services.EmailService
import tcs.application.usecases.*
import tcs.application.usecases.implementation.*
import tcs.domain.team.facade.TeamFacade
import tcs.domain.user.facade.UserFacade
import tcs.domain.team.repositories.TeamRepository

@Configuration
class UseCaseBeanConfiguration {
    @Bean
    fun acceptStudent(
        teamFacade: TeamFacade,
        emailService: EmailService,
        userFacade: UserFacade,
        teamRepository: TeamRepository
    ): AcceptStudent {
        return AcceptStudentImplementation(teamFacade, emailService, userFacade, teamRepository);
    }

    @Bean
    fun addTeamMember(
        teamFacade: TeamFacade,
        emailService: EmailService,
        userFacade: UserFacade,

        teamRepository: TeamRepository
    ): AddTeamMember {
        return AddTeamMemberImplementation(teamFacade, emailService, userFacade, teamRepository);
    }

    @Bean
    fun changeLiaison(
        teamFacade: TeamFacade,
        emailService: EmailService,
        userFacade: UserFacade
    ): ChangeLiaison {
        return ChangeLiaisonImplementation(teamFacade, emailService, userFacade);
    }

    @Bean
    fun createTeam(
        teamFacade: TeamFacade,
    ): CreateTeam {
        return CreateTeamImplementation(teamFacade);
    }

    @Bean
    fun createTeamParameters(
        teamFacade: TeamFacade,
    ): CreateTeamParameters {
        return CreateTeamParametersImplementation(teamFacade);
    }

    @Bean
    fun modifyTeamParameters(
        teamFacade: TeamFacade,
    ): ModifyTeamParameters {
        return ModifyTeamParametersImplementation(teamFacade);
    }

    @Bean
    fun joinTeam(
        teamFacade: TeamFacade,
    ): JoinTeam {
        return JoinTeamImplementation(teamFacade);
    }

    @Bean
    fun quitTeam(
        teamFacade: TeamFacade,
        emailService: EmailService,
        userFacade: UserFacade,
        teamRepository: TeamRepository
    ): QuitTeam {
        return QuitTeamImplementation(teamFacade, emailService, userFacade, teamRepository);
    }

    @Bean
    fun registerUser(
        userFacade: UserFacade
    ): RegisterUser {
        return RegisterUserImplementation(userFacade);
    }

    @Bean
    fun removeTeamMember(
        teamFacade: TeamFacade,
        emailService: EmailService,
        userFacade: UserFacade,
        teamRepository: TeamRepository
    ): RemoveTeamMember {
        return RemoveTeamMemberImplementation(teamFacade, emailService, userFacade, teamRepository);
    }

    @Bean
    fun updateTeamParameters(
        teamFacade: TeamFacade
    ): UpdateTeamParameters {
        return UpdateTeamParametersImplementation(teamFacade);
    }
}