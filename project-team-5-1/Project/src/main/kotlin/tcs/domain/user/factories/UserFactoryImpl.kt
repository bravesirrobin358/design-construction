package tcs.domain.user.factories

import tcs.application.dtos.queries.UserRegisterDto
import tcs.domain.user.entities.Role
import tcs.domain.user.entities.User
import tcs.domain.user.entities.valueObjects.CourseList

class UserFactoryImpl() : UserFactory {
    override fun createUser(userInfo: UserRegisterDto): User {
        return User(
            userInfo.id,
            userInfo.firstName!!,
            userInfo.givenName!!,
            userInfo.email!!,
            CourseList(),
            Role.valueOf(userInfo.role),
        )
    }

}