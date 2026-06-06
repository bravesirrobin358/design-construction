package tcs.infrastructure.springdata.entities.user

import com.google.cloud.firestore.annotation.DocumentId
import com.google.cloud.spring.data.firestore.Document

@Document(collectionName = "appUsers")
data class InstructorSdEntity (
    @DocumentId
    var id: String = "",
    var firstName: String = "",
    var givenName: String = "",
    var email: String = "",
    var schoolId: String = "",
    var courseList: List<String> = emptyList(),
    var role: String = ""
)