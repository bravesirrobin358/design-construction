package tcs.infrastructure.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import tcs.adapters.repositories.converters.LocalDateTimeConverter
import tcs.infrastructure.controller.data.*
import tcs.infrastructure.security.SecurityUtil
import tcs.infrastructure.service.TeamManagementService
import tcs.infrastructure.springdata.entities.team.TeamParametersSdEntity
import tcs.infrastructure.springdata.entities.team.TeamSdEntity
import tcs.infrastructure.springdata.entities.user.InstructorSdEntity
import tcs.infrastructure.springdata.entities.user.StudentSdEntity
import tcs.infrastructure.springdata.entities.user.UserSdEntity
import java.time.LocalDate
import java.time.LocalDateTime

@RestController
class WebController (
   val teamManagementService: TeamManagementService
) {
    @PutMapping("/acceptStudent")
    fun acceptStudent(
        @RequestParam teamId: String,
        @RequestParam studentId: String
    ): ResponseEntity<String> {
        val liaisonId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.acceptStudent(liaisonId, teamId, studentId)
        return if (status) ResponseEntity.ok("Student accepted") else ResponseEntity.status(400).body("Error: Could not accept student")
    }

    @PutMapping("/addTeamMember")
    fun addTeamMember(
        @RequestParam teamId: String,
        @RequestParam userId: String
    ): ResponseEntity<String> {
        val instructorId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.addTeamMember(instructorId, teamId, userId)
        return if (status) ResponseEntity.ok("Team member added") else ResponseEntity.status(400).body("Error: Could not add team member")
    }

    @PutMapping("/changeLiaison")
    fun changeLiaison(
        @RequestParam teamId: String,
        @RequestParam studentId: String
    ): ResponseEntity<String> {
        // TODO: authenticate instructor
        val status = teamManagementService.changeLiaison(teamId, studentId)
        return if (status) ResponseEntity.ok("Liaison changed") else ResponseEntity.status(400).body("Error: Could not change liaison")
    }

    @PostMapping("/createTeam")
    fun createTeam(
        @RequestParam teamName: String,
        @RequestParam courseCode: String
    ): ResponseEntity<String> {
        // make authenticated user liaison of the team
        val liaisonId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.createTeam(teamName, liaisonId, courseCode)
        return if (status) ResponseEntity.ok("Team created") else ResponseEntity.status(400).body("Error: Could not create team")
    }

    @PostMapping("/createTeamParameters")
    fun createTeamParameters(
        @RequestBody request: CreateTeamParametersRequest
    ): ResponseEntity<String> {
        // TODO: figure out what format deadline needs to be, maybe return specific error if in the wrong format
        val instructorId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.createTeamParameters(instructorId, request.teamParametersId, request.minTeamSize, request.maxTeamSize, LocalDate.parse(request.teamFormationDeadLine).atStartOfDay())
        return if (status) ResponseEntity.ok("Team parameters created") else ResponseEntity.status(400).body("Error: Could not create team parameters")
    }

    @PutMapping("/joinTeam")
    fun joinTeam(
        @RequestParam teamId: String,
    ): ResponseEntity<String> {
        val studentId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.joinTeam(teamId, studentId)
        return if (status) ResponseEntity.ok("Joined team") else ResponseEntity.status(400).body("Error: Could not join team")
    }

    @PutMapping("/modifyTeamParameters")
    fun modifyTeamParameters(
        @RequestBody request: ModifyTeamParametersRequest
    ): ResponseEntity<String> {
        val instructorId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.modifyTeamParameters(instructorId, request.teamParametersId, request.minTeamSize, request.maxTeamSize, LocalDate.parse(request.teamFormationDeadLine).atStartOfDay())
        return if (status) ResponseEntity.ok("Team parameters modified") else ResponseEntity.status(400).body("Error: Could not modify team parameters")
    }

    @PutMapping("/quitTeam")
    fun quitTeam(
        @RequestParam teamId: String,
    ): ResponseEntity<String> {
        val studentId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.quitTeam(teamId, studentId)
        return if (status) ResponseEntity.ok("Quit team") else ResponseEntity.status(400).body("Error: Could not quit team")
    }

    @PutMapping("/removeTeamMember")
    fun removeTeamMember(
        @RequestParam teamId: String,
        @RequestParam studentId: String
    ): ResponseEntity<String> {
        // TODO: authenticate instructor
        val instructorId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.removeTeamMember(instructorId, teamId, studentId)
        return if (status) ResponseEntity.ok("Team member removed") else ResponseEntity.status(400).body("Error: Could not remove team member")
    }

    // what's the difference between this and modifyTeamParameters?
    // both are different use cases
    @PostMapping("/updateTeamParameters")
    fun updateTeamParameters(
        @RequestBody request: ModifyTeamParametersRequest
    ): ResponseEntity<String> {
        // TODO: figure out what format deadline needs to be, maybe return specific error if in the wrong format
        val instructorId = SecurityUtil.getUserFirestoreId()
        val status = teamManagementService.updateTeamParameters(instructorId, request.teamParametersId, request.minTeamSize, request.maxTeamSize, LocalDate.parse(request.teamFormationDeadLine).atStartOfDay())
        return if (status) ResponseEntity.ok("Team parameters updated") else ResponseEntity.status(400).body("Error: Could not update team parameters")
    }


    /**
     * Register a user
     * Note: Email and userId are retrieved from jwt token
     */
    @PostMapping("/register")
    fun registerUser(@RequestBody request: RegisterUserParametersRequest): ResponseEntity<String> {
        // note: firestore entry for this user does not yet exist
        // this function creates that entry
        val userId = SecurityUtil.getUserFirestoreId()
        val email = SecurityUtil.getLoggedInUserEmail()
        val status = teamManagementService.registerUser(userId, request.schoolId, request.firstName, request.givenName, email, request.role)
        return if (status) ResponseEntity.ok("User registered") else ResponseEntity.status(400).body("Error: Could not register user")
    }

    @GetMapping("teams")
    fun getTeams(
        @RequestParam courseCode: String
    ): Flux<TeamResponse> {
        return teamManagementService.getTeams(courseCode).map{
            TeamResponse(
                it.id,
                it.name,
                it.dateOfCreation,
                it.isComplete,
                it.courseCode,
                it.teamMembers,
                it.candidateMembers,
                it.liaison,
                TeamParameterResponse(
                    it.teamParameters.minTeamSize,
                    it.teamParameters.maxTeamSize,
                    LocalDateTimeConverter.toLocalDateTime(it.teamParameters.teamFormationDeadline)
                )
            )
        }
    }

    @GetMapping("users")
    fun getUsers(
        @RequestParam userIds: List<String>
    ): Flux<UserSdEntity> {
        return teamManagementService.getUsers(userIds)
    }

    @GetMapping("teamParameters")
    fun getTeamParameters(
        @RequestParam id: String
    ): Mono<TeamParameterResponse> {
        return teamManagementService.getTeamParameters(id).map {
            TeamParameterResponse(
                it.minTeamSize,
                it.maxTeamSize,
                LocalDateTimeConverter.toLocalDateTime(it.teamFormationDeadline))
        }
    }

    @GetMapping("getLoggedInUser")
    fun getLoggedInUser(): Mono<UserSdEntity> {
        val userId = SecurityUtil.getUserFirestoreId()
        return teamManagementService.getUser(userId.toString())
    }

    @GetMapping("getUsers")
    fun getAllUsers(): Flux<UserSdEntity> {
        return teamManagementService.getAllUsers()
    }

    @GetMapping("getStudents")
    fun getAllStudents(): Flux<StudentSdEntity> {
        return teamManagementService.getAllStudents()
    }

    @GetMapping("getInstructors")
    fun getAllInstructors(): Flux<InstructorSdEntity> {
        return teamManagementService.getAllInstructors()
    }
}