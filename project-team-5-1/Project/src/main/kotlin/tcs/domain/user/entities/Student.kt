package tcs.domain.user.entities


import tcs.domain.team.entities.Team
import tcs.domain.user.entities.valueObjects.CourseList
import java.util.UUID

class Student(
    id: UUID,
    firstName: String,
    givenName: String,
    email: String,
    courseList: CourseList,
    var schoolId: String,
    var studyProgram: String,
    var team: MutableMap<String, UUID> // courseId, teamId
) : User(id, firstName, givenName, email, courseList, Role.Student) {
    fun getTeamId(courseId: String): UUID? {
        return team[courseId]
    }

    fun removeTeam(courseId: String){
        team.remove(courseId)
    }

    fun addTeam(courseId: String, newTeam: Team){
        team[courseId] = newTeam.id
    }
}