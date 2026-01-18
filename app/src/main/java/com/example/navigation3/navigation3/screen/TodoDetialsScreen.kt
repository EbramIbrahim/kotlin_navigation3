package com.example.navigation3.navigation3.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TodoDetailsScreen(
    modifier: Modifier = Modifier,
    todo: String,
    viewModel: TodoDetailsViewModel = viewModel {
        TodoDetailsViewModel(todo = todo)
    },
    ) {
    val todo = viewModel.todoDetails.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = todo.value.todo,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }

}










