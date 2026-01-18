package com.example.navigation3.navigation3.screen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoDetailsViewModel(
    val todo: String
) : ViewModel() {


    private val _todoDetails = MutableStateFlow(TodoDetails(todo = todo))

    val todoDetails = _todoDetails.asStateFlow()


    data class TodoDetails(
        val todo: String,
    )
}