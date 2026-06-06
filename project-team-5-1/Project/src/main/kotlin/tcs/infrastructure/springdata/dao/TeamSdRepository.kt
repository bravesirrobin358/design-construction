package tcs.infrastructure.springdata.dao

import com.google.cloud.spring.data.firestore.FirestoreReactiveRepository
import tcs.infrastructure.springdata.entities.team.TeamSdEntity

interface TeamSdRepository : FirestoreReactiveRepository<TeamSdEntity> {
}