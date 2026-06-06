package tcs.adapters.repositories

import org.springframework.stereotype.Component
import tcs.adapters.repositories.converters.UserSdConverter
import tcs.domain.user.entities.User
import tcs.domain.user.repositories.UserRepository
import tcs.infrastructure.springdata.dao.UserSdRepository
import java.util.*

@Component
class UserSdAdapter (
    private val repo: UserSdRepository,
    private val converter: UserSdConverter,
): UserRepository {
    override fun save(user: User) {
        val userSd = converter.convertToSd(user)
        repo.save(userSd).block()
    }

    override fun findById(userId: UUID): User? {
        return repo
            .findById(userId.toString())
            .map { converter.convertToModel(it) }
            .block()
    }
}