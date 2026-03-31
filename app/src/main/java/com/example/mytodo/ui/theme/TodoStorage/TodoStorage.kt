package com.io.mytodo

import androidx.compose.runtime.mutableStateListOf
import com.example.mytodo.TodoModel

object TodoStorage {
    val tasks = mutableStateListOf<TodoModel>()

    fun deleteItem(item: TodoModel) {
        tasks.remove(item)
    }

    // 1 - получить индекс элемента
    // 2 - проверить наличие
    // 3 - обновить элемент
    // 4 - получить элемент
    // 5- поменять значение
    fun setChecked(id: String, isCompleted: Boolean) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            tasks[index] = tasks[index].copy(completed = isCompleted)
        }
    }
}