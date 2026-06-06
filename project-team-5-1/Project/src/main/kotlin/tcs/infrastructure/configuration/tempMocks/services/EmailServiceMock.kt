package tcs.contracts.testStubs.services

import tcs.application.services.EmailService

class EmailServiceMock : EmailService {
    override fun sendStudentAddedToTeam(email: String, teamName: String, courseCode: String) {
        TODO("Not yet implemented")
    }

    override fun sendStudentRemovedFromTeam(email: String, teamName: String, courseCode: String) {
        TODO("Not yet implemented")
    }


}
