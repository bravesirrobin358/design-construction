package tcs.domain.user.facade

import tcs.application.dtos.queries.UserRegisterDto
import tcs.domain.user.entities.User
import java.util.UUID

interface UserFacade {
    fun assignInstructorToCourse(instructorId: UUID, courseId: String): Boolean
    fun removeInstructorFromCourse(instructorId: UUID, courseId: String): Boolean
    fun getInstructorCourses(instructorId: UUID): List<String>
    fun addStudentToCourse(studentId: UUID, courseId: String): Boolean
    fun removeStudentFromCourse(studentId: UUID, courseId: String): Boolean
    fun getStudentsCourses(studentId: UUID): List<String>
    fun createUser(userInfo: UserRegisterDto): User?
    fun updateUser(userInfo: UserRegisterDto): Boolean
    fun getUserEmailAddress(userId: UUID): String?
    fun getStudentEmailAddress(userId: UUID): String?
    fun getInstructorEmailAddress(userId: UUID): String?
    fun addTeamToUser(userId:UUID, teamId:UUID): Boolean
    fun removeTeamFromUser(userId:UUID, teamId:UUID): Boolean
}