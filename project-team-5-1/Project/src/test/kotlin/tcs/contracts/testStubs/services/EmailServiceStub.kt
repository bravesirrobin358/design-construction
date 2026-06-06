package tcs.contracts.testStubs.services

import tcs.application.services.EmailService

class EmailServiceStub : EmailService {
    override fun sendStudentAddedToTeam(email: String, teamName: String, courseCode: String) {
        println("Email sent to $email")
    }

    override fun sendStudentRemovedFromTeam(email: String, teamName: String, courseCode: String) {
        println("Email sent to $email")
    }


}
