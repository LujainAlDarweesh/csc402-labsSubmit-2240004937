package com.example.studyplanner

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface StudyTaskDao {

    @Query("SELECT * FROM study_tasks")
    suspend fun getAllTasks(): List<StudyTask>

    @Insert
    suspend fun insertTask(task: StudyTask)

    @Update
    suspend fun updateTask(task: StudyTask)

    @Query("DELETE FROM study_tasks WHERE id = :id")
    suspend fun deleteTask(id: Int)

    @Query("SELECT COUNT(*) FROM study_tasks WHERE isDone = 0")
    suspend fun countUnfinished(): Int
}