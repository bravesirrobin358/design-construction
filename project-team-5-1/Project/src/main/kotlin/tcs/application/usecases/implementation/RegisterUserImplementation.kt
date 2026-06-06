package tcs.application.usecases.implementation

import tcs.application.dtos.queries.UserRegisterDto
import tcs.application.usecases.JoinTeam
import tcs.application.usecases.RegisterUser
import tcs.domain.user.facade.UserFacade
import java.util.*

class RegisterUserImplementation(
    private val userFacade: UserFacade
) : RegisterUser {
    override fun registerUser(accountInfo: UserRegisterDto): Boolean {
        val user = userFacade.createUser(accountInfo);
        return user != null;
    }
}