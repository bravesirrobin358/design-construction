package tcs.contracts.steps


import tcs.application.services.DomainEventEmitter
import tcs.contracts.Utils
import tcs.domain.team.entities.Team
import tcs.domain.team.entities.valueObjects.Liaison
import tcs.domain.team.entities.valueObjects.TeamMembers
import tcs.domain.team.facade.TeamFacade
import tcs.domain.team.facade.implementation.TeamFacadeImpl
import tcs.domain.team.factories.TeamFactory
import tcs.domain.team.repositories.TeamParametersRepository
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.entities.Instructor
import tcs.domain.user.entities.Student
import tcs.domain.user.entities.User
import tcs.domain.user.entities.valueObjects.CourseList
import tcs.domain.user.repositories.StudentRepository
import tcs.domain.user.repositories.InstructorRepository
import tcs.domain.user.repositories.UserRepository
import java.util.*

fun createUser(userRepository: UserRepository): User {
    val user = User(
        UUID.randomUUID(),
        "fName",
        "lName",
        "email@email.com",
        CourseList()
    )
    userRepository.save(user)
    return user
}

fun createInstructor(instructorRepository: InstructorRepository): Instructor {
    val instructor = Instructor(
        UUID.randomUUID(),
        "firstName",
        "lastName",
        "email@email.com",
        CourseList(),
        UUID.randomUUID().toString())
    instructorRepository.save(instructor)
    return instructor;
}

fun createStudent(studentRepository: StudentRepository): Student {
    val student = Student(
        UUID.randomUUID(),
        "firstName",
        "last",
        "email@email.com",
        CourseList(),
        UUID.randomUUID().toString(),
        Utils.defaultCourse,
        HashMap())
    studentRepository.save(student)
    return student;
}

fun createTeam(teamRepository: TeamRepository, liaisonId: UUID): Team {
    val team = Team (
        UUID.randomUUID(),
        "teamName",
        Date(),
        false,
        "SEG3102",
        TeamMembers(),
        TeamMembers(),
        Liaison(liaisonId),
        )
    teamRepository.save(team)
    return team
}

fun createTeam(teamRepository: TeamRepository): Team {
    val team = Team (
        UUID.randomUUID(),
        "teamName",
        Date(),
        false,
        "SEG3102",
        TeamMembers(),
        TeamMembers(),
        Liaison(UUID.randomUUID()),
        )
    teamRepository.save(team)
    return team
}

fun createFullTeam(teamRepository: TeamRepository, studentRepository: StudentRepository, liaisonId: UUID): Team {
    val teamMembers = TeamMembers();
    for (i in 1..Utils.genericTeamParam.maxTeamSize) {
        val student = createStudent(studentRepository)
        teamMembers.addMember(student.id)
    }
    val team = Team (
        UUID.randomUUID(),
        "teamName",
        Date(),
        false,
        "SEG3102",
        teamMembers,
        TeamMembers(),
        Liaison(liaisonId),
        )
    teamRepository.save(team)
    return team
}

fun createFullTeam(teamRepository: TeamRepository, studentRepository: StudentRepository): Team {
    val teamMembers = TeamMembers();
    for (i in 1..Utils.genericTeamParam.maxTeamSize) {
        val student = createStudent(studentRepository)
        teamMembers.addMember(student.id)
    }
    val team = Team (
        UUID.randomUUID(),
        "teamName",
        Date(),
        false,
        "SEG3102",
        teamMembers,
        TeamMembers(),
        Liaison(UUID.randomUUID()))
    teamRepository.save(team)
    return team
}
