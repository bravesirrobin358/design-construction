package tcs.application.usecases

import tcs.application.dtos.queries.UserRegisterDto

interface RegisterUser {
    fun registerUser(accountInfo: UserRegisterDto): Boolean
}