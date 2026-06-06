package tcs.adapters.repositories

import org.springframework.stereotype.Component
import tcs.adapters.repositories.converters.InstructorSdConverter
import tcs.domain.user.entities.Instructor
import tcs.domain.user.repositories.InstructorRepository
import tcs.infrastructure.springdata.dao.InstructorSdRepository
import java.util.*

@Component
class InstructorSdAdapter(
    private val converter: InstructorSdConverter,
    private val repo: InstructorSdRepository
): InstructorRepository {
    override fun save(instructor: Instructor) {
        val entity = converter.convertToSd(instructor)
        repo.save(entity).block()
    }

    override fun findById(userId: UUID): Instructor? {
        return repo
            .findById(userId.toString())
            .block()
            ?.let { converter.convertToModel(it) }
    }
}