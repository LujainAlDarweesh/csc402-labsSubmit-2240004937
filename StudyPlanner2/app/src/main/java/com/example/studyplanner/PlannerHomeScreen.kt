package com.example.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class PlannerUiState(
    val greeting: String = "Welcome to Study Planner!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} done",
            style = MaterialTheme.typography.titleMedium
        )

        Button(
            onClick = onCompleteTask,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Complete a Task")
        }
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember {
        mutableStateOf(PlannerUiState())
    }

    PlannerHomeScreen(
        uiState = uiState,
        onCompleteTask = {
            uiState = uiState.copy(
                completedTasks = uiState.completedTasks + 1
            )
        }
    )
}

@Preview(
    showBackground = true,
    name = "Nothing Done Yet"
)
@Composable
private fun PlannerHomeEmptyPreview() {
    PlannerHomeScreen(
        uiState = PlannerUiState(
            totalTasks = 7,
            completedTasks = 0
        ),
        onCompleteTask = {}
    )
}

@Preview(
    showBackground = true,
    name = "All Tasks Completed"
)
@Composable
private fun PlannerHomeCompletedPreview() {
    PlannerHomeScreen(
        uiState = PlannerUiState(
            totalTasks = 7,
            completedTasks = 7
        ),
        onCompleteTask = {}
    )
}