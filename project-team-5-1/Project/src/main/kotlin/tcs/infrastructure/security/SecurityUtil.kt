package tcs.infrastructure.security

import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import java.util.UUID

class SecurityUtil {
    companion object {
        private fun getLoggedInUserId(): String {
            val authentication = SecurityContextHolder.getContext().authentication
            return authentication.name
        }

        fun getUserFirestoreId(): UUID {
            return UUID.nameUUIDFromBytes(getLoggedInUserId().toByteArray())
        }

        fun getLoggedInUserEmail(): String {
            val authentication = SecurityContextHolder.getContext().authentication
            return (authentication.principal as Jwt).claims["email"] as String
        }
    }
}