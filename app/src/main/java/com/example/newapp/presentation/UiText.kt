package com.example.newapp.presentation

import android.content.Context
import androidx.annotation.StringRes

sealed class UiText {

    data class DynamicString(val value: String): UiText()

    class StringResource(
        @StringRes val id: Int,
        val args: Array<Any> = arrayOf()
    ): UiText()
// The below code works in Composable
//    @Composable
//    fun asString(): String{
//        return when(this){
//            is DynamicString ->value
//            is StringResource -> LocalContext.current.getString(id,*args)
//        }
//    }

    fun asString(context: Context):String{
        return when(this){
            is DynamicString -> value
            is StringResource -> context.getString(id,*args)
        }
    }
}