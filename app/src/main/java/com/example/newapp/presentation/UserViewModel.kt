package com.example.newapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newapp.domain.AuthRepository
import com.example.newapp.domain.DataError
import com.example.newapp.domain.Result
import com.example.newapp.domain.UserDataValidator
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val userDataValidator: UserDataValidator,
    private val repository: AuthRepository
): ViewModel() {

    private val eventChannel = Channel<UserEvent>()
    val events = eventChannel.receiveAsFlow()

    fun OnRegister(password: String){

        val result = userDataValidator.validatePassword(password)




        when(result){
            is Result.Error -> {
                when(result.error){
                    UserDataValidator.PasswordError.TOO_SHORT -> TODO()
                    UserDataValidator.PasswordError.NO_UPPERCASE -> TODO()
                    UserDataValidator.PasswordError.NO_DIGIT -> TODO()
                }
            }
            is Result.Success -> {
            }

        }

        viewModelScope.launch {

            when(val result1 = repository.register(password)){
                is Result.Error -> {
                    val errorMessage= result1.error.asUiText()
                    eventChannel.send(UserEvent.Error(errorMessage))
                }
                is Result.Success -> {
                    result1.data
                }
            }
        }



    }
}

    sealed interface UserEvent{
        data class Error(val error: UiText): UserEvent
    }