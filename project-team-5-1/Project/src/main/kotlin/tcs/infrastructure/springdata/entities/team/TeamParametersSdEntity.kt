package tcs.infrastructure.springdata.entities.team

import com.google.cloud.Timestamp
import com.google.cloud.firestore.annotation.DocumentId
import com.google.cloud.spring.data.firestore.Document

@Document(collectionName = "teamParameters")
data class TeamParametersSdEntity(
    @DocumentId var id: String = "",
    var minTeamSize: Int = 0,
    var maxTeamSize: Int = 0,
    var teamFormationDeadline: Timestamp = Timestamp.now(),
)
