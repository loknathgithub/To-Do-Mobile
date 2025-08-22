package com.example.notesapp

import androidx.lifecycle.LiveData
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

interface NoteDao {

    @Insert
    suspend fun insert(note:Note)

    @Delete
    suspend fun delete(note:Note)

    @Update
    suspend fun update(note: Note)

    @Query("Delete from note_table")
    fun deleteAllNotes()

    @Query("Select * from note_table Order by priority ASC")
    fun getAllNotes(): LiveData<MutableList<Note>>


}