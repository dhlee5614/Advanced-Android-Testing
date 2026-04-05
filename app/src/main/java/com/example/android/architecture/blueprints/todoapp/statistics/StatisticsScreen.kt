package com.example.android.architecture.blueprints.todoapp.statistics

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.android.architecture.blueprints.todoapp.tasks.TasksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen() {
    val viewModel: StatisticsViewModel = viewModel()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Statistics") }
            )
        }
    ) {
        innerPadding ->
        var activeTasksPercent by remember { mutableStateOf<Float?>(null)}
        viewModel.activeTasksPercent.observe(LocalLifecycleOwner.current) { value ->
            value?.let {
                activeTasksPercent = it
            }
        }
        Column(Modifier.padding(innerPadding)) {
            Text("Statistics ${activeTasksPercent}")
        }
    }
}