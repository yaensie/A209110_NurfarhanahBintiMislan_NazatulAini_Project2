package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.R
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.MindfulnessTask
import kotlinx.coroutines.launch

@Composable
fun MindfulnessScreen(
    tasks: List<MindfulnessTask>,
    onBack: () -> Unit,
    onToggleTask: (Int, Boolean) -> Unit,
    onAddTask: (String) -> Unit,
    onEditTask: (Int, String) -> Unit
) {

    var newTask by remember { mutableStateOf("") }
    var editTaskIndex by remember { mutableStateOf<Int?>(null) }

    val total = tasks.size
    val checked = tasks.count { it.isDone }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        painter = painterResource(R.drawable.back),
                        contentDescription = "Back"
                    )
                }

                Spacer(Modifier.width(8.dp))

                Text(
                    "Mindfulness To-Do",
                    style = MaterialTheme.typography.displayMedium
                )
            }

            Spacer(Modifier.height(12.dp))

            // ➕ Add task
            Row {
                OutlinedTextField(
                    value = newTask,
                    onValueChange = { newTask = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Add new task") }
                )

                Spacer(Modifier.width(8.dp))

                Button(
                    onClick = {

                        if (newTask.isNotBlank()) {

                            if (editTaskIndex != null) {

                                onEditTask(editTaskIndex!!, newTask)
                                editTaskIndex = null

                            } else {

                                onAddTask(newTask)
                            }

                            newTask = ""
                        }
                    }
                ) {
                    Text("+")
                }
            }

            Spacer(Modifier.height(16.dp))

            // 📋 Task list
            tasks.forEachIndexed { index, task ->

                var isEditing by remember { mutableStateOf(false) }
                var editedText by remember { mutableStateOf(task.title) }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(MaterialTheme.shapes.large),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    tonalElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Checkbox(
                            checked = task.isDone,
                            onCheckedChange = {
                                onToggleTask(index, it)
                            }
                        )

                        if (isEditing) {

                            OutlinedTextField(
                                value = editedText,
                                onValueChange = { editedText = it },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )

                            Spacer(Modifier.width(8.dp))

                            Button(
                                onClick = {

                                    onEditTask(index, editedText)

                                    isEditing = false

                                    scope.launch {
                                        snackbarHostState.showSnackbar("Saved To-Do")
                                    }
                                }
                            ) {
                                Text("Save")
                            }

                        } else {

                            Text(
                                text = task.title,
                                modifier = Modifier.weight(1f)
                            )

                            IconButton(
                                onClick = {
                                    isEditing = true
                                }
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.edit),
                                    contentDescription = "Edit"
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Progress: $checked / $total",
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MindfulnessScreenPreview() {
    A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme {
        MindfulnessScreen(
            tasks = listOf(
                MindfulnessTask(1, "Wake up in the morning"),
                MindfulnessTask(2, "Briskwalks 30 minutes"),
                MindfulnessTask(3, "Make a breakfast"),
                MindfulnessTask(4, "Journal")
            ),
            onBack = {},
            onToggleTask = { _, _ -> },
            onAddTask = {},
            onEditTask = { _, _ -> }
        )
    }
}