package sa.edu.iau.cshj.manarstudyplanner

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

// Study Planner UI State
data class PlannerUiState(
    val greeting: String = "Welcome Manar!",
    val totalTasks: Int = 3,
    val completedTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

// Home Screen
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (String) -> Unit,
    onCompleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} tasks completed"
        )

        Text(
            text = "My Study Tasks",
            style = MaterialTheme.typography.titleLarge
        )

        uiState.tasks.forEach { task ->
            Button(
                onClick = { onTaskClick(task) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(task)
            }
        }

        Button(
            onClick = onCompleteClick,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Complete a task")
        }
    }
}

// Preview 1
@Preview(showBackground = true, name = "Tasks pending")
@Composable
private fun PlannerPendingPreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                tasks = listOf(
                    "Study Kotlin",
                    "Lab 5 Report",
                    "Review CSC 402"
                )
            ),
            onTaskClick = {},
            onCompleteClick = {}
        )
    }
}

// Preview 2
@Preview(showBackground = true, name = "Tasks completed")
@Composable
private fun PlannerCompletedPreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                completedTasks = 3,
                tasks = listOf(
                    "Study Kotlin",
                    "Lab 5 Report",
                    "Review CSC 402"
                )
            ),
            onTaskClick = {},
            onCompleteClick = {}
        )
    }
}

// Home Route - Owns the State
@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit
) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Welcome Manar!",
                totalTasks = 3,
                completedTasks = 0,
                tasks = listOf(
                    "Study Kotlin",
                    "Lab 5 Report",
                    "Review CSC 402"
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = onTaskClick,
        onCompleteClick = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        }
    )
}