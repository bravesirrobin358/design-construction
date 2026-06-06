package tcs.contracts.testStubs.repositories

import tcs.domain.user.entities.Student
import tcs.domain.user.repositories.StudentRepository
import java.util.*
import kotlin.collections.HashMap

class StudentRepositoryStub: StudentRepository {
    private val students: MutableMap<UUID, Student> = HashMap()

    override fun save(user: Student) {
        students[user.id] = user
    }

    override fun findById(userId: UUID): Student? = students[userId]
}