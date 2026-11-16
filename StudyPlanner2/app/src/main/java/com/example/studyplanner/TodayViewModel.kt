package com.example.studyplanner

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodayViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = StudyDatabase
        .getDatabase(application)
        .studyTaskDao()

    private val _uiState = MutableStateFlow(TodayUiState())

    val uiState: StateFlow<TodayUiState> =
        _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            var tasks = dao.getAllTasks()

            // Add sample tasks only when database is empty
            if (tasks.isEmpty()) {
                dao.insertTask(
                    StudyTask(
                        title = "Read Chapter 11",
                        course = "Mobile Apps"
                    )
                )
                dao.insertTask(
                    StudyTask(
                        title = "Lab 8 report",
                        course = "Mobile Apps"
                    )
                )
                dao.insertTask(
                    StudyTask(
                        title = "Revise SQL joins",
                        course = "Databases"
                    )
                )

                tasks = dao.getAllTasks()
            }

            _uiState.update {
                it.copy(
                    isLoading = false,
                    tasks = tasks
                )
            }
        }
    }

    fun onTaskCheckedChange(task: StudyTask, done: Boolean) {
        viewModelScope.launch {
            dao.updateTask(task.copy(isDone = done))

            _uiState.update { state ->
                state.copy(
                    tasks = state.tasks.map {
                        if (it.id == task.id) {
                            it.copy(isDone = done)
                        } else {
                            it
                        }
                    },
                    message = if (done) "Marked as done" else null
                )
            }
        }
    }

    fun onMessageShown() {
        _uiState.update {
            it.copy(message = null)
        }
    }
}