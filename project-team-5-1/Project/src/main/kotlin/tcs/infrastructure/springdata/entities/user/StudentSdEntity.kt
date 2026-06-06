package tcs.infrastructure.springdata.entities.user

import com.google.cloud.firestore.annotation.DocumentId
import com.google.cloud.spring.data.firestore.Document

@Document(collectionName = "appUsers")
data class StudentSdEntity (
    @DocumentId var id: String = "",
    var firstName: String = "",
    var givenName: String = "",
    var email: String = "",
    var courseList: List<String> = emptyList(),
    var studyProgram: String = "",
    var schoolId: String = "",
    var team: Map<String, String> = HashMap(), // courseId, teamId
    var role: String = ""
)