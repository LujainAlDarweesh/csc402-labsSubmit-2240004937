package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


data class TeamTask(
    val id: Int,
    val title: String,
    val owner: String,
    val isDone: Boolean = false
)



@Composable
fun TaskTrackerScreen(
    modifier: Modifier = Modifier
) {

    val tasks = remember {

        mutableStateListOf(

            TeamTask(
                1,
                "Design UI",
                "Zainab",
                true
            ),

            TeamTask(
                2,
                "Create Database",
                "Zainab",
                true
            ),

            TeamTask(
                3,
                "Write Documentation",
                "Zainab"
            ),

            TeamTask(
                4,
                "Testing",
                "Zainab"
            )
        )
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Text(
                "Done\n${tasks.count { it.isDone }}"
            )

            Text(
                "Open\n${tasks.count { !it.isDone }}"
            )

            Text(
                "Total\n${tasks.size}"
            )

        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {


            items(tasks) { task ->


                TaskRow(
                    task = task,
                    onToggle = {

                        val index = tasks.indexOf(task)

                        tasks[index] =
                            task.copy(
                                isDone = !task.isDone
                            )

                    }
                )

            }
        }



        Button(
            onClick = {

                tasks.add(

                    TeamTask(
                        id = tasks.size + 1,
                        title = "New task",
                        owner = "Zainab"
                    )

                )

            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Add task")

        }

    }

}



@Composable
fun TaskRow(
    task: TeamTask,
    onToggle: () -> Unit
) {


    Card(
        modifier = Modifier.fillMaxWidth()
    ) {


        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {


            Checkbox(

                checked = task.isDone,

                onCheckedChange = {
                    onToggle()
                }

            )


            Column {

                Text(

                    text = task.title,

                    textDecoration =
                        if (task.isDone)
                            TextDecoration.LineThrough
                        else
                            null

                )


                Text(
                    text = task.owner
                )

            }

        }

    }

}



@Preview(showBackground = true)
@Composable
fun TaskTrackerPreview() {

    TaskTrackerScreen()

}
