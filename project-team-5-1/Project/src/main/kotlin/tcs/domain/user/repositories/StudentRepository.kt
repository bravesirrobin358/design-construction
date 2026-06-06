package tcs.domain.user.repositories

import reactor.core.publisher.Mono
import tcs.domain.user.entities.Student
import java.util.UUID

interface StudentRepository {
    fun save(user: Student)
    fun findById(userId: UUID): Student?
}