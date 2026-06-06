package tcs.adapters.repositories

import org.springframework.stereotype.Component
import tcs.adapters.repositories.converters.StudentSdConverter
import tcs.domain.user.entities.Student
import tcs.domain.user.repositories.StudentRepository
import tcs.infrastructure.springdata.dao.StudentSdRepository
import java.util.*

@Component
class StudentSdAdapter (
    private val repo: StudentSdRepository,
    private val converter: StudentSdConverter
    ): StudentRepository {

    override fun save(user: Student) {
        val studentSd = converter.convertToSd(user)
        repo.save(studentSd).block()
    }

    override fun findById(userId: UUID): Student? {
        return repo
            .findById(userId.toString())
            .map { converter.convertToModel(it) }
            .block()
    }
}