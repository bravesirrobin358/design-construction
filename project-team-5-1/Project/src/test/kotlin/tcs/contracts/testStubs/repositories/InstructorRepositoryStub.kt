package tcs.contracts.testStubs.repositories

import tcs.domain.user.entities.Instructor
import tcs.domain.user.repositories.InstructorRepository
import java.util.*
import kotlin.collections.HashMap

class InstructorRepositoryStub: InstructorRepository {
        private val instructors: MutableMap<UUID, Instructor> = HashMap()

        override fun save(instructor: Instructor) {
            instructors[instructor.id] = instructor
        }

        override fun findById(userId: UUID): Instructor? = instructors[userId]

}