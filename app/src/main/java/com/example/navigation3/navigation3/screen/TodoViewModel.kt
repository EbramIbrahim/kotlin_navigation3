package com.example.navigation3.navigation3.screen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoViewModel: ViewModel() {


    private val _todoList = MutableStateFlow(
        (1..100).map { "Todo $it" }
    )

    val todoList = _todoList.asStateFlow()
}