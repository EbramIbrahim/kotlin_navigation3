package com.example.navigation3.navigation3.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {

    @Serializable
    data object TodoList : Route, NavKey

    @Serializable
    data class TodoDetails(val todo: String) : Route, NavKey

}