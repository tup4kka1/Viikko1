package com.example.viikko1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viikko1.domain.Task
import com.example.viikko1.domain.addTask
import com.example.viikko1.domain.filterByDone
import com.example.viikko1.domain.sortByDueDate
import com.example.viikko1.domain.taskList
import com.example.viikko1.domain.toggleDone

@Composable
fun Home() {
    var tasks by remember { mutableStateOf(taskList) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {


        Button(onClick = {
                val newTask = Task(
                    id = tasks.size + 1,
                    title = "tyhjä task",
                    description = "",
                    priority = 0,
                    dueDate = "",
                    done = false)
            tasks = addTask(tasks, newTask) }) { Text("New task") }

        Button(onClick = { tasks = filterByDone(tasks, true) }) { Text("Done tasks") }

        Button(onClick = { tasks = sortByDueDate(tasks) }) { Text("Sort duedate") }

        Button(onClick = { tasks = taskList }) { Text("Show all") }

        Text(text = "Tasks")

        tasks.forEach { task ->
            Row(modifier = Modifier.padding(vertical = 6.dp)
            ) {
                Text("${task.title}  ${if(task.done) "DONE" else ""}", modifier = Modifier.weight(1f))

                Button(onClick = { tasks = toggleDone(tasks, task.id) }) { Text("done")
                }
            }
        }
    }
}
