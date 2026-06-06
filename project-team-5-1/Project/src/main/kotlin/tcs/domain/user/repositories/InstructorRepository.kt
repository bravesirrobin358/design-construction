package tcs.domain.user.repositories

import tcs.domain.user.entities.Instructor
import tcs.domain.user.entities.User
import java.util.*

interface InstructorRepository {
    fun save(instructor: Instructor)
    fun findById(userId: UUID): Instructor?
}