package tcs.adapters.services.implementation.application

import org.springframework.stereotype.Component
import tcs.application.services.EmailService
import tcs.infrastructure.service.EmailProvider


@Component
class EmailServiceAdapter(val provider: EmailProvider): EmailService {
    override fun sendStudentRemovedFromTeam(email: String, teamName: String, courseCode: String) {
        provider.sendEmail("tcs@gmail.com", email, "Team removal",
            "You have been removed from the team $teamName in course $courseCode."
        )
    }

    override fun sendStudentAddedToTeam(email: String, teamName: String, courseCode: String) {
        provider.sendEmail("tcs@gmail.com", email, "Team joined", "You have been added to the team $teamName in course $courseCode.")
    }
}