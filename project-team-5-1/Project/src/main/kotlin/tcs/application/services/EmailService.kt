package tcs.application.services

interface EmailService {
    fun sendStudentRemovedFromTeam(email: String, teamName: String, courseCode: String)
    fun sendStudentAddedToTeam(email: String, teamName: String, courseCode: String)
}
