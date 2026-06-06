package tcs.infrastructure.springdata.dao

import com.google.cloud.spring.data.firestore.FirestoreReactiveRepository
import org.springframework.stereotype.Repository
import tcs.infrastructure.springdata.entities.user.InstructorSdEntity

@Repository
interface InstructorSdRepository: FirestoreReactiveRepository<InstructorSdEntity> {

}