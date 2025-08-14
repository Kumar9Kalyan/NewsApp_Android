package com.example.newapp.data

import com.example.newapp.domain.AuthRepository
import com.example.newapp.domain.DataError
import com.example.newapp.domain.Result
import com.example.newapp.domain.User
import retrofit2.HttpException

class AuthRepositoryImpl: AuthRepository {

    override suspend fun register(password: String): Result<User, DataError.Network> {

        //API call logic
      return  try {
            val user = User("Krishna","Universe","known@universe.com")
            Result.Success(user)
        }catch (e: HttpException){
            when(e.code()){
                408 -> Result.Error(DataError.Network.REQUEST_TIMEOUT)
                404 -> Result.Error(DataError.Network.NOT_FOUND)
                413 -> Result.Error(DataError.Network.PAYLOAD_TOO_LARGE)
                else -> Result.Error(DataError.Network.UNKNOWN)
            }
        }
    }
}