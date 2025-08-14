package com.example.newapp.presentation

import com.example.newapp.R
import com.example.newapp.domain.DataError
import com.example.newapp.domain.Result

fun DataError.asUiText(): UiText{
    return when(this){
        DataError.Network.REQUEST_TIMEOUT -> UiText.StringResource(
            R.string.the_request_timed_out
        )

        DataError.Network.SERVER_ERROR -> UiText.StringResource(
            R.string.server_error
        )
        else -> UiText.StringResource(
            R.string.unknown
        )
    }
}

fun Result.Error<*,DataError>.asErrorUiText(): UiText{
    return error.asUiText()
}