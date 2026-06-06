
package tcs.domain.user.factories

import tcs.domain.user.entities.User
import tcs.application.dtos.queries.UserRegisterDto
import tcs.domain.user.entities.Instructor
import tcs.domain.user.entities.Student


interface UserFactory {
    fun createUser(userInfo: UserRegisterDto): User
}