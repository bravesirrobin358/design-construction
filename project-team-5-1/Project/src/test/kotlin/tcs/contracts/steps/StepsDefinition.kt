package tcs.contracts.steps

import UserFacadeImpl
import io.cucumber.java8.En
import io.cucumber.java8.Scenario
import org.assertj.core.api.Assertions.assertThat
import org.mockito.MockitoAnnotations
import tcs.application.dtos.queries.TeamCreateDto
import tcs.application.dtos.queries.TeamMemberDto
import tcs.application.dtos.queries.TeamParametersDto
import tcs.application.dtos.queries.UserRegisterDto
import tcs.application.usecases.implementation.*
import tcs.contracts.Utils
import tcs.contracts.Utils.genericTeamParam
import tcs.contracts.testStubs.factories.TeamFactoryStub
import tcs.contracts.testStubs.factories.TeamParametersFactoryStub
import tcs.contracts.testStubs.factories.UserFactoryStub
import tcs.contracts.testStubs.repositories.*
import tcs.contracts.testStubs.services.DomainEventEmitterStub
import tcs.contracts.testStubs.services.EmailServiceStub
import tcs.domain.team.entities.Team
import tcs.domain.team.facade.implementation.TeamFacadeImpl
import tcs.domain.user.entities.Instructor
import tcs.domain.user.entities.Student
import java.util.*

class StepsDefinition : En {
    // repositories
    private val userRepository = UserRepositoryStub()
    private val studentRepository = StudentRepositoryStub()
    private val teamRepository = TeamRepositoryStub()
    private val instructorRepository = InstructorRepositoryStub()
    private val teamParametersRepository = TeamParametersRepositoryStub()

    private val domainEventEmitter = DomainEventEmitterStub()
    private val emailService = EmailServiceStub()

    private val teamFactory = TeamFactoryStub()
    private val userFactory = UserFactoryStub()
    private val teamParametersFactory = TeamParametersFactoryStub()

    private var instructor: Instructor? = null
    private var team: Team? = null
    private var signedInStudent: Student? = null
    private var studentToAdd: Student? = null
    private var success: Boolean? = null
    private var studentToRemove: Student? = null
    private var teamDto: TeamCreateDto? = null
    private var teamParamDto: TeamParametersDto? = null
    private var userRegisterDto: UserRegisterDto? = null

    init {
        Before { _: Scenario ->
            MockitoAnnotations.openMocks(this)
        }

        Given("the instructor is signed in") {
            instructor = createInstructor(instructorRepository)
            assertThat(instructor).isNotNull
        }

        Given("the student is signed in") {
            signedInStudent = createStudent(studentRepository)
            assertThat(signedInStudent).isNotNull
        }

        And("the student is a liaison") {
            team = createTeam(teamRepository, signedInStudent!!.id)
            teamParamDto = TeamParametersDto(
                team!!.id,
                genericTeamParam.minTeamSize,
                genericTeamParam.maxTeamSize,
                genericTeamParam.teamFormationDeadline,

            )
            val createTeamParameters = CreateTeamParametersImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
            )
            createTeamParameters.createTeamParameters(signedInStudent!!.id, teamParamDto!!)
            assertThat(team).isNotNull()
            assertThat(team?.liaison).isNotNull
            assertThat(team?.liaison?.userId).isNotNull
        }

        Given("the quitting student is signed in") {
            studentToRemove = createStudent(studentRepository)
            assertThat(studentToRemove).isNotNull()
        }

        Given("the user has provided valid registration information") {
            userRegisterDto = UserRegisterDto(UUID.randomUUID(), "password", "firstName", "givenName", "email")
            assertThat(userRegisterDto).isNotNull
        }

        Given("the user has provided invalid registration information") {
            userRegisterDto = UserRegisterDto(UUID.randomUUID(), null, "firstName", "givenName", "email")
            assertThat(userRegisterDto).isNotNull
        }

        And("the student has selected a member to remove") {
            signedInStudent = createStudent(studentRepository)
            assertThat(signedInStudent).isNotNull
        }

        And("the instructor has entered valid parameters") {
            team = createTeam(teamRepository)
            teamParamDto = TeamParametersDto(
                team!!.id,
                genericTeamParam.minTeamSize,
                genericTeamParam.maxTeamSize,
                genericTeamParam.teamFormationDeadline,

            )
            assertThat(teamParamDto).isNotNull
        }

        And("the instructor has entered invalid parameters") {
            team = createTeam(teamRepository)
            teamParamDto = TeamParametersDto(Utils.genericTeamParam.id, -1, 0, Utils.genericTeamParam.teamFormationDeadline)
            assertThat(teamParamDto).isNotNull
        }

        And("the quitting student is a member of the selected team") {
            team = createTeam(teamRepository)
            teamParamDto = TeamParametersDto(
                team!!.id,
                genericTeamParam.minTeamSize,
                genericTeamParam.maxTeamSize,
                genericTeamParam.teamFormationDeadline,

                )
            val createTeamParameters = CreateTeamParametersImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
            )
            createTeamParameters.createTeamParameters(studentToRemove!!.id, teamParamDto!!)
            team?.teamMembers?.addMember(studentToRemove!!.id)
            studentToRemove!!.team[Utils.defaultCourse] = team!!.id
            assertThat(team?.teamMembers?.getMembers()?.contains(studentToRemove!!.id))
        }

        And("the user has selected a team to join") {
            team = createTeam(teamRepository, signedInStudent!!.id)
            assertThat(team).isNotNull
        }

        And("the user has selected a team") {
            team = createTeam(teamRepository, signedInStudent!!.id)
            assertThat(team).isNotNull
        }

        And("the user has selected a student to be added") {
            studentToAdd = createStudent(studentRepository)
            assertThat(studentToAdd).isNotNull
        }

        And("the instructor has selected a student to be added") {
            studentToAdd = createStudent(studentRepository)
            assertThat(studentToAdd).isNotNull
        }

        And("the selected student has not already joined a team") {
            assertThat(studentToAdd!!.team.contains(Utils.defaultCourse)).isFalse()
            assertThat(studentRepository)
        }

        And("the selected student has already joined a team") {
            val team = createTeam(teamRepository)
            team.addMember(studentToAdd!!.id)
            studentToAdd!!.team[Utils.defaultCourse] = team.id
            assertThat(studentToAdd!!.team[Utils.defaultCourse]).isEqualTo(team.id)
        }

        And("the student has selected one or more students to accept") {
            studentToAdd = createStudent(studentRepository)
            team!!.candidateMembers.addMember(studentToAdd!!.id)
            assertThat(studentToAdd).isNotNull()
        }

        And("the number of students does not exceed the team's maximum size") {
            assertThat(team!!.teamMembers.getMembers().size < Utils.genericTeamParam.maxTeamSize)
        }

        And("the number of students exceeds the team's maximum size") {
            team = createFullTeam(teamRepository, studentRepository, signedInStudent!!.id)
            assertThat(team!!.teamMembers.getMembers().size == Utils.genericTeamParam.maxTeamSize)
        }


        And("the instructor has selected a member to remove") {
            team = createTeam(teamRepository)
            studentToRemove = createStudent(studentRepository)
            assertThat(studentToRemove).isNotNull()
            assertThat(team).isNotNull()
            team?.addMember(studentToRemove!!.id)
            studentToRemove!!.team[Utils.defaultCourse] = team!!.id
        }

        And("the instructor has selected a team to add to") {
            team = createTeam(teamRepository)
            teamParamDto = TeamParametersDto(
                team!!.id,
                genericTeamParam.minTeamSize,
                genericTeamParam.maxTeamSize,
                genericTeamParam.teamFormationDeadline,

            )
            val createTeamParameters = CreateTeamParametersImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
            )
            createTeamParameters.createTeamParameters(instructor!!.id, teamParamDto!!)
            assertThat(team).isNotNull()
        }

        And("the selected team is not full") {
            val teamPara = teamParametersRepository.findById(team!!.id)
            assertThat(team!!.teamMembers.getMembers().size < teamPara!!.maxTeamSize)
        }

        And("the selected team is full") {
            team = createFullTeam(teamRepository, studentRepository)
            assertThat(team!!.teamMembers.getMembers().size == Utils.genericTeamParam.maxTeamSize)
        }

        And("the team name and member list is valid") {
            val student = createStudent(studentRepository)
            teamDto = TeamCreateDto(UUID.randomUUID(), "Team Name", student.id, false, "SEG")
            assertThat(teamDto).isNotNull
        }

        And("the team name or member list is invalid") {
            team = createTeam(teamRepository)
            teamDto = TeamCreateDto(UUID.randomUUID(), team!!.name, Utils.teamMemberDto.userId, false, "SEG")
        }

        And("the student has selected a team to join") {
            team = createTeam(teamRepository)
            teamParamDto = TeamParametersDto(
                team!!.id,
                genericTeamParam.minTeamSize,
                genericTeamParam.maxTeamSize,
                genericTeamParam.teamFormationDeadline,

            )


            val createTeamParameters = CreateTeamParametersImplementation(
                TeamFacadeImpl(
                        teamRepository,
                teamFactory,
                domainEventEmitter,
                studentRepository,
                teamParametersRepository,
                teamParametersFactory)
            )
            createTeamParameters.createTeamParameters(signedInStudent!!.id, teamParamDto!!)

            assertThat(team).isNotNull
        }

        And("the student has not already joined a team") {
            assertThat(signedInStudent!!.team[Utils.defaultCourse]).isNull()
        }

        // When
        When("the application command ModifyTeamParameters is invoked") {
            val teamFacade = TeamFacadeImpl(
                teamRepository,
                teamFactory,
                domainEventEmitter,
                studentRepository,
                teamParametersRepository,
                teamParametersFactory)
            val modifyTeamParameters = ModifyTeamParametersImplementation(teamFacade)
            success = modifyTeamParameters.modifyTeamParameters(instructor!!.id, teamParamDto!!)
        }

        When("the application command QuitTeam is invoked") {
            val teamFacade = TeamFacadeImpl(
                teamRepository,
                teamFactory,
                domainEventEmitter,
                studentRepository,
                teamParametersRepository,
                teamParametersFactory)
            val userFacade = UserFacadeImpl(userRepository, instructorRepository, studentRepository, userFactory, domainEventEmitter, teamRepository)
            val quitTeam = QuitTeamImplementation(teamFacade, emailService, userFacade, teamRepository)
            success = quitTeam.quitTeam(team!!.id, studentToRemove!!.id)
        }

        When("the application command RemoveTeamMember is invoked") {
            val teamFacade = TeamFacadeImpl(
                teamRepository,
                teamFactory,
                domainEventEmitter,
                studentRepository,
                teamParametersRepository,
                teamParametersFactory)
            val userFacade = UserFacadeImpl(userRepository, instructorRepository, studentRepository, userFactory, domainEventEmitter, teamRepository)
            val removeTeamMember = RemoveTeamMemberImplementation(teamFacade, emailService, userFacade, teamRepository)
            success = removeTeamMember.removeTeamMember(instructor!!.id, team!!.id, studentToRemove!!.id)
        }

        When("the application command RegisterUser is invoked") {
            val userFacade = UserFacadeImpl(userRepository, instructorRepository, studentRepository, userFactory, domainEventEmitter, teamRepository)
            val registerUser = RegisterUserImplementation(userFacade)
            success = registerUser.registerUser(userRegisterDto!!)
        }

        When("the application command AddTeamMember is invoked") {
            val teamFacade = TeamFacadeImpl(
                teamRepository,
                teamFactory,
                domainEventEmitter,
                studentRepository,
                teamParametersRepository,
                teamParametersFactory)
            val userFacade = UserFacadeImpl(userRepository, instructorRepository, studentRepository, userFactory, domainEventEmitter, teamRepository)
            val addTeamMember = AddTeamMemberImplementation(teamFacade, emailService, userFacade, teamRepository)
            success = addTeamMember.addTeamMember(instructor!!.id, team!!.id, studentToAdd!!.id)
        }

        When("the application command CreateTeam is invoked") {
            teamParamDto = TeamParametersDto(
                UUID.nameUUIDFromBytes("SEG".toByteArray()),
                genericTeamParam.minTeamSize,
                genericTeamParam.maxTeamSize,
                genericTeamParam.teamFormationDeadline,

                )
            val createTeamParameters = CreateTeamParametersImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
            )
            createTeamParameters.createTeamParameters(teamDto!!.liaisonId, teamParamDto!!)
            try {
                val teamFacade = TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
                val createTeam = CreateTeamImplementation(teamFacade)
                success = createTeam.createTeam(teamDto!!)
            } catch (e: Exception) {
                success = false
                println(e.message)
            }

        }

        When("application command CreateTeamParameters is invoked") {
            val createTeamParameters = CreateTeamParametersImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
            )

            success = createTeamParameters.createTeamParameters(instructor!!.id, teamParamDto!!)
        }

        When("application command AcceptStudent is invoked") {
            val teamFacade = TeamFacadeImpl(
                teamRepository,
                teamFactory,
                domainEventEmitter,
                studentRepository,
                teamParametersRepository,
                teamParametersFactory)
            val userFacade = UserFacadeImpl(userRepository, instructorRepository, studentRepository, userFactory, domainEventEmitter, teamRepository)
            val acceptStudent = AcceptStudentImplementation(teamFacade, emailService, userFacade, teamRepository)
            println("try accepting")
            success = acceptStudent.acceptStudent(signedInStudent!!.id, team!!.id, studentToAdd!!.id)
        }

        When("the application command UpdateTeamParameters is invoked") {
            val updateTeamParameters = UpdateTeamParametersImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)
            )
            success = updateTeamParameters.updateTeamParameters(instructor!!.id, teamParamDto!!)
        }

        When("application command JoinTeam is invoked") {
            val joinTeam = JoinTeamImplementation(
                TeamFacadeImpl(
                    teamRepository,
                    teamFactory,
                    domainEventEmitter,
                    studentRepository,
                    teamParametersRepository,
                    teamParametersFactory)

            )
            success = joinTeam.joinTeam(team!!.id, signedInStudent!!.id)
        }

        // Then
        Then("the students are added to the team") {
            assertThat(success).isTrue()
            assertThat(team!!.teamMembers.getMembers().any { it == studentToAdd!!.id }).isTrue()
        }

        Then("the student is notified") {
            assertThat(success).isTrue()
        }

        Then("the student is removed from the selected team") {
            assertThat(success).isTrue()
            assertThat(studentToRemove!!.team[Utils.defaultCourse]).isNull()
            assertThat(team!!.teamMembers.getMembers().any { it == studentToRemove!!.id }).isFalse()
        }

        Then("The user is registered") {
            assertThat(success).isTrue()
            assertThat(userRepository.findById(userRegisterDto!!.id)).isNotNull()
        }


        Then("the user is returned to the instructor's operation menu") {
            assertThat(success).isTrue()
        }

        Then("the user is returned to the operation choices menu") {
            assertThat(success).isTrue()
        }


        Then("an error message is displayed") {
            assertThat(success).isFalse()
        }

        Then("the user is returned to the student operation choices menu") {
            assertThat(success).isTrue()
        }

        Then("the parameters are added") {
            val team = teamRepository.findById(team!!.id)
            val teamPara = teamParametersRepository.findById(team!!.id)
            assertThat(teamPara!!.minTeamSize).isEqualTo(teamParamDto!!.minTeamSize)
            assertThat(teamPara.maxTeamSize).isEqualTo(teamParamDto!!.maxTeamSize)
            assertThat(teamPara.teamFormationDeadline).isEqualTo(teamParamDto!!.teamFormationDeadline)
        }

        Then("the user is added to the team") {
            assertThat(success).isTrue()
            assertThat(team!!.candidateMembers.getMembers().any { it == signedInStudent!!.id }).isTrue()
        }

        Then("the user is notified") {
            assertThat(success).isTrue()
        }

        Then("the user's status is set to pending") {
            assertThat(success).isTrue()
        }

        Then("the team is created") {
            assertThat(success).isTrue()
            assertThat(teamRepository.existsByName(teamDto!!.name, "SEG3102")).isTrue()
        }

        And("notify the removed member") {
            assertThat(success).isTrue()
        }

        And("each member is notified that they have been accepted") {

        }

        And("an acknowledgement message is displayed") {
            assertThat(success).isTrue()
        }
    }
}