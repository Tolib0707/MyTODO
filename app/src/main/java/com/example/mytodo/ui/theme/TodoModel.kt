package com.example.mytodo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mytodo.ui.theme.MyTodoTheme
import com.io.mytodo.TodoStorage
import java.util.UUID

data class TodoModel(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val completed: Boolean
)

@Composable
fun TodoItem(item: TodoModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { TodoStorage.deleteItem(item) }
        ) {
            Icon(Icons.Default.Delete, contentDescription = null)
        }

        Text(
            text = item.name,
            textDecoration = if (item.completed) {
                TextDecoration.LineThrough
            } else {
                TextDecoration.None
            }
        )

        Checkbox(
            checked = item.completed,
            onCheckedChange = { isChecked ->
                TodoStorage.setChecked(item.id, isChecked)
            }
        )
    }
}

@Preview
@Composable
private fun TodoItemPreview() = MyTodoTheme {
    TodoItem(
        item = TodoModel(
            name = "Task 1",
            completed = true
        )
    )
}