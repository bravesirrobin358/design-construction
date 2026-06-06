package tcs.infrastructure.springdata.dao

import com.google.cloud.spring.data.firestore.FirestoreReactiveRepository
import org.springframework.stereotype.Repository
import tcs.infrastructure.springdata.entities.school.SchoolUserSdEntity

@Repository
interface SchoolUserSdRepository: FirestoreReactiveRepository<SchoolUserSdEntity> {
}