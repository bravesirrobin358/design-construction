package tcs.infrastructure.springdata.entities.team

import com.google.cloud.firestore.annotation.DocumentId
import com.google.cloud.spring.data.firestore.Document
import java.util.*
import kotlin.collections.ArrayList

@Document(collectionName = "teams")
data class TeamSdEntity (
    @DocumentId var id: String = "",
    var name: String = "",
    var dateOfCreation: Date = Date(),
    var isComplete: Boolean = false,
    var courseCode: String = "",
    var teamMembers: List<String> = ArrayList(),
    var candidateMembers: List<String> = ArrayList(),
    // note: this refers to liaisonId
    var liaison: String = "",
    var teamParameters: TeamParametersSdEntity = TeamParametersSdEntity(),
)