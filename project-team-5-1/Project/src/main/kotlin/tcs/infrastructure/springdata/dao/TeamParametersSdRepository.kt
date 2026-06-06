package tcs.infrastructure.springdata.dao

import com.google.cloud.spring.data.firestore.FirestoreReactiveRepository
import org.springframework.stereotype.Repository
import tcs.infrastructure.springdata.entities.team.TeamParametersSdEntity

@Repository
interface TeamParametersSdRepository: FirestoreReactiveRepository<TeamParametersSdEntity> {
}