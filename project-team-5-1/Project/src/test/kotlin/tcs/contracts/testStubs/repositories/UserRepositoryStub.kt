package tcs.contracts.testStubs.repositories

import tcs.domain.user.entities.User
import tcs.domain.user.repositories.InstructorRepository
import tcs.domain.user.repositories.UserRepository
import java.util.*
import kotlin.collections.HashMap

class UserRepositoryStub : UserRepository {
    private val users: MutableMap<UUID, User> = HashMap()

    override fun save(user: User) {
        users[user.id] = user
    }

    override fun findById(userId: UUID): User? = users[userId]
}