package tcs.domain.user.repositories

import tcs.domain.user.entities.Student
import tcs.domain.user.entities.User
import java.util.*

interface UserRepository {
    fun save(user: User)
    fun findById(userId: UUID): User?
}