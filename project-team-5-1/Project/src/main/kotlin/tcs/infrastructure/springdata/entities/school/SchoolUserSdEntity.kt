package tcs.infrastructure.springdata.entities.school

import com.google.cloud.firestore.annotation.DocumentId
import com.google.cloud.spring.data.firestore.Document

@Document(collectionName = "schoolUsers")
data class SchoolUserSdEntity(
    @DocumentId val id: String = "",
    var courseList: List<String> = ArrayList(),
    var studyProgram: String = "",
)

