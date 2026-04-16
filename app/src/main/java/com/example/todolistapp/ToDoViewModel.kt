package com.example.todolistapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ToDoViewModel : ViewModel() {

    val taskList = mutableStateListOf<Task>()

    fun populateTaskList() {
        addTask("Buy eggs")
        addTask("Drop eggs")
        addTask("Buy more eggs")
        addTask("Buy sugar")
        addTask("Buy flour")
        addTask("Buy butter")
        addTask("Buy mixing bowl")
        addTask("Mix batter")
        addTask("Eat batter")
        addTask("Get sick")
        addTask("Take nap")
    }

    fun moveTaskDown(task: Task) {
        addTask(task.body)
        taskList.remove(task)
    }

    fun toggleAllTasks() {
        taskList.forEachIndexed { index, task ->
            taskList[index] = task.copy(completed = false)
        }
    }

    fun deleteAllTasks() {
        taskList.removeAll { it.completed }
    }

    fun addTask(body: String) {
        taskList.add(Task(body = body))
    }

    fun deleteTask(task: Task) {
        taskList.remove(task)
    }

    fun toggleTaskCompleted(task: Task) {
        val index = taskList.indexOf(task)
        taskList[index] = taskList[index].copy(completed = !task.completed)
    }
}