package tcs.contracts.testStubs.factories

import tcs.application.dtos.queries.UserRegisterDto
import tcs.domain.user.entities.User
import tcs.domain.user.entities.valueObjects.CourseList
import tcs.domain.user.factories.UserFactory

class UserFactoryStub: UserFactory {
    override fun createUser(userInfo: UserRegisterDto): User {
        return User(
            userInfo.id,
            userInfo.firstName ?: "",
            userInfo.givenName ?: "",
            userInfo.email ?: "",
            CourseList()
        )
    }

}