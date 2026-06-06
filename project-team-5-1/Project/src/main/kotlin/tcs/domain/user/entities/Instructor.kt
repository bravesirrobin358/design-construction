package tcs.domain.user.entities

import tcs.domain.user.entities.valueObjects.CourseList
import java.util.UUID

class Instructor(
    id: UUID,
    firstName: String,
    givenName: String,
    email: String,
    courseList: CourseList,
    var schoolId: String,
) : User(id, firstName, givenName, email, courseList, Role.Instructor)
