import tcs.domain.user.repositories.InstructorRepository
import tcs.domain.user.factories.UserFactory
import tcs.domain.user.facade.UserFacade
import tcs.domain.user.entities.User
import tcs.domain.user.events.InstructorAssignedEvent
import tcs.domain.user.events.StudentAddedEvent
import tcs.domain.user.events.StudentUpdatedEvent
import tcs.domain.user.events.InstructorUpdatedEvent
import tcs.domain.user.events.UserCreatedEvent
import tcs.domain.user.events.UserUpdatedEvent
import tcs.application.services.DomainEventEmitter
import tcs.application.dtos.queries.UserRegisterDto
import tcs.domain.team.repositories.TeamRepository
import tcs.domain.user.repositories.StudentRepository
import tcs.domain.user.repositories.UserRepository
import java.util.UUID
import java.util.Date

class UserFacadeImpl(
    private val userRepository: UserRepository,
    private val instructorRepository: InstructorRepository,
    private val studentRepository: StudentRepository,
    private val userFactory: UserFactory,
    private val eventEmitter: DomainEventEmitter,
    private val teamRepository: TeamRepository
) : UserFacade {

    override fun assignInstructorToCourse(instructorId: UUID, courseId: String): Boolean {
        val user = instructorRepository.findById(instructorId)
        if (user == null) {
            return false
        } else {
            val success = user.addCourse(courseId)
            if (success) {
                instructorRepository.save(user)
                eventEmitter.emit(InstructorAssignedEvent(courseId, instructorId, Date()))
            }
            return success
        }
    }

    override fun removeInstructorFromCourse(instructorId: UUID, courseId: String): Boolean {
        val user = instructorRepository.findById(instructorId)
        if (user == null) {
            return false
        } else {
            val success = user.removeCourse(courseId)
            if (success) {
                instructorRepository.save(user)
                eventEmitter.emit(InstructorUpdatedEvent(instructorId, user, Date()))
            }
            return success
        }
    }

    override fun getInstructorCourses(instructorId: UUID): List<String> {
        val user = instructorRepository.findById(instructorId)
        if (user == null) {
            return emptyList()
        } else {
            val courses = user.getCourses()
            instructorRepository.save(user)
            // no event because no change in state
            return courses
        }
    }
   
    override fun addStudentToCourse(studentId: UUID, courseId: String): Boolean {
        val user = studentRepository.findById(studentId)
        if (user == null) {
            return false
        } else {
            val success = user.addCourse(courseId)
            if (success) {
                studentRepository.save(user)
                eventEmitter.emit(StudentAddedEvent(studentId, courseId, Date()))
            }
            return success
        }
    }


    override fun removeStudentFromCourse(studentId: UUID, courseId: String): Boolean {
        val user = studentRepository.findById(studentId)
        if ( user  == null ) {
            return false
        } else {
            val success = user.removeCourse(courseId)
            if (success) {
                studentRepository.save(user)
                eventEmitter.emit(StudentUpdatedEvent(studentId, user, Date()))
            }
        }
        return true

    }

    override fun getStudentsCourses(studentId: UUID): List<String> {
        val user = studentRepository.findById(studentId)
        if (user != null) {
            val courses = user.getCourses()
            studentRepository.save(user)
            // no event because no change in state
            return courses
        } else {
            return emptyList()
        }
    }


    override fun createUser(userInfo: UserRegisterDto): User? {
        if (userInfo.email == null || userInfo.firstName == null || userInfo.givenName == null) {
            return null
        }
        val user = userFactory.createUser(userInfo)
        userRepository.save(user)
        eventEmitter.emit(UserCreatedEvent(user.id, Date()))
        return user
    }

    override fun updateUser(userInfo: UserRegisterDto): Boolean {
        if (userInfo.email == null || userInfo.firstName == null || userInfo.givenName == null) {
            return false
        }
        val user = userRepository.findById(userInfo.id)
        if (user == null) {
            return false
        } else {
            user.updateUser(userInfo.firstName, userInfo.givenName, userInfo.email)
            userRepository.save(user)
            eventEmitter.emit(UserUpdatedEvent(userInfo.id, user, Date()))
        }
        return true
    }

    override fun getUserEmailAddress(userId: UUID): String? {
        val user = userRepository.findById(userId)
        if (user == null) {
            return null
        } else {
            return user.email
        }
    }

    override fun getStudentEmailAddress(userId: UUID): String? {
        val user = studentRepository.findById(userId)
        if (user == null) {
            return null
        } else {
            return user.email
        }
    }

    override fun getInstructorEmailAddress(userId: UUID): String? {
        val user = instructorRepository.findById(userId)
        if (user == null) {
            return null
        } else {
            return user.email
        }
    }

    override fun addTeamToUser(userId:UUID, teamId:UUID): Boolean {
        val team = teamRepository.findById(teamId)
        val student = studentRepository.findById(userId)
        if (team == null || student == null) {
            return false
        }
        student.addTeam(team.courseCode, team)
        studentRepository.save(student)
        return true
    }

    override fun removeTeamFromUser(userId:UUID, teamId:UUID): Boolean {
        val team = teamRepository.findById(teamId)
        val student = studentRepository.findById(userId)
        if (team == null || student == null) {
            return false
        }
        student.removeTeam(team.courseCode)
        studentRepository.save(student)
        return true
    }
}