package tcs.infrastructure.service

import org.springframework.stereotype.Service
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import tcs.application.dtos.queries.TeamCreateDto
import tcs.application.dtos.queries.TeamParametersDto
import tcs.application.dtos.queries.UserRegisterDto
import tcs.application.usecases.*
import tcs.infrastructure.springdata.dao.*
import tcs.infrastructure.springdata.entities.team.TeamParametersSdEntity
import tcs.infrastructure.springdata.entities.team.TeamSdEntity
import tcs.infrastructure.springdata.entities.user.InstructorSdEntity
import tcs.infrastructure.springdata.entities.user.StudentSdEntity
import tcs.infrastructure.springdata.entities.user.UserSdEntity
import java.time.LocalDateTime
import java.util.*

@Service
class TeamManagementService (
    private val acceptStudent: AcceptStudent,
    private val addTeamMember: AddTeamMember,
    private val changeLiaison: ChangeLiaison,
    private val createTeam: CreateTeam,
    private val createTeamParameters: CreateTeamParameters,
    private val joinTeam: JoinTeam,
    private val modifyTeamParameters: ModifyTeamParameters,
    private val quitTeam: QuitTeam,
    private val registerUser: RegisterUser,
    private val removeTeamMember: RemoveTeamMember,
    private val updateTeamParameters: UpdateTeamParameters,

    private val teamRepo: TeamSdRepository,
    private val userRepo: UserSdRepository,
    private val teamParametersRepo: TeamParametersSdRepository,
    private val studentRepo: StudentSdRepository,
    private val schoolUserRepo: SchoolUserSdRepository,
    private val instructorSdRepo: InstructorSdRepository
) {
    fun acceptStudent(liaisonId: UUID, teamId: String, studentId: String): Boolean {
        return acceptStudent.acceptStudent(liaisonId, UUID.fromString(teamId), UUID.fromString(studentId))
    }

    fun addTeamMember(instructorId: UUID, teamId: String, userId: String): Boolean {
        return addTeamMember.addTeamMember(instructorId, UUID.fromString(teamId), UUID.fromString(userId));
    }

    fun changeLiaison(teamId: String, studentId: String): Boolean {
        return changeLiaison.changeLiaison(UUID.fromString(teamId), UUID.fromString(studentId))
    }

    fun createTeam(teamName: String, liaisonId: UUID, courseCode: String): Boolean {
        val teamCreateDto = TeamCreateDto(
            UUID.randomUUID(),
            teamName,
            liaisonId,
            false,
            courseCode
        )

        return createTeam.createTeam(teamCreateDto)
    }

    fun createTeamParameters(instructorId: UUID, teamParamsID: String, minTeamSize: Int, maxTeamSize: Int, deadline: LocalDateTime): Boolean {
        val teamParametersDto = TeamParametersDto(
            UUID.nameUUIDFromBytes(teamParamsID.toByteArray()),
            minTeamSize,
            maxTeamSize,
            deadline,

        )

        return createTeamParameters.createTeamParameters(instructorId, teamParametersDto)
    }

    fun joinTeam(teamId: String, studentId: UUID): Boolean {
        return joinTeam.joinTeam(UUID.fromString(teamId), studentId)
    }

    fun modifyTeamParameters(instructorId: UUID, teamParamsId: String, minTeamSize: Int, maxTeamSize: Int, deadline: LocalDateTime): Boolean {
        val teamParametersDto = TeamParametersDto(
            UUID.fromString(teamParamsId),
            minTeamSize,
            maxTeamSize,
            deadline,
            )

        return modifyTeamParameters.modifyTeamParameters(instructorId, teamParametersDto)
    }

    fun quitTeam(teamId: String, studentId: UUID): Boolean {
        return quitTeam.quitTeam(UUID.fromString(teamId), studentId)
    }

    fun registerUser(id: UUID, schoolId: String, firstName: String, givenName: String, email: String, role: String): Boolean {
        val registerUserDto = UserRegisterDto(
            id = id,
            firstName = firstName,
            givenName = givenName,
            email = email,
            role = role,
            schoolId = schoolId,
        )
        val success = registerUser.registerUser(registerUserDto)
        if (success) {
            schoolUserRepo.findById(schoolId).flatMap { schoolUser ->
                studentRepo.findById(id.toString()).flatMap { student ->
                    student.courseList = schoolUser.courseList
                    student.studyProgram = schoolUser.studyProgram
                    student.schoolId = schoolUser.id
                    studentRepo.save(student)
                }
            }.subscribe()
        }
        return success
    }

    fun removeTeamMember(instructorId: UUID, teamId: String, studentId: String): Boolean {
        return removeTeamMember.removeTeamMember(instructorId, UUID.fromString(teamId), UUID.fromString(studentId))
    }

    fun updateTeamParameters(instructorId: UUID, teamParametersId: String, minTeamSize: Int, maxTeamSize: Int, teamFormationDeadLine: LocalDateTime): Boolean {
        val teamParametersDto = TeamParametersDto(
            UUID.nameUUIDFromBytes(teamParametersId.toByteArray()),
            minTeamSize,
            maxTeamSize,
            teamFormationDeadLine,

        )

        return updateTeamParameters.updateTeamParameters(instructorId, teamParametersDto)
    }

    fun getTeams(courseCode: String): Flux<TeamSdEntity> {
        return teamRepo
            .findAll()
            .filter { it.courseCode == courseCode }.flatMap { team ->
                teamParametersRepo.findById(team.id).map {
                    params ->
                    team.teamParameters = params
                    team
                }.switchIfEmpty(
                    teamParametersRepo.findById(UUID.nameUUIDFromBytes(team.courseCode.toByteArray()).toString()).map {
                        courseParams ->
                        team.teamParameters = courseParams
                        team
                    }
                )
            }
    }

    fun getUser(userId: String): Mono<UserSdEntity>{
        return userRepo.findById(userId)
    }

    fun getUsers(usersIds: List<String>): Flux<UserSdEntity> {
        return userRepo.findAllById(usersIds)
    }

    fun getTeamParameters(id: String): Mono<TeamParametersSdEntity> {
        return teamParametersRepo.findById(id)
    }

    fun getAllUsers(): Flux<UserSdEntity> {
        return userRepo.findAll()
    }

    fun getAllStudents(): Flux<StudentSdEntity> {
        return studentRepo.findAll().filter{it.role == "Student"}
    }

    fun getAllInstructors(): Flux<InstructorSdEntity> {
        return instructorSdRepo.findAll().filter{it.role == "Instructor"}
    }

}