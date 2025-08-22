package com.example.notesapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NoteViewModel(application: Application): AndroidViewModel(application) {

    private val repository: NoteRepository
     val allNotes: LiveData<MutableList<Note>>

    init {
        val dao= NoteDatabase.getDatabase(application).getNoteDao()
        repository= NoteRepository(dao)
        allNotes=repository.allNotes

    }
    fun deleteNote(note:Note)=viewModelScope.launch {
        repository.delete(note)
    }
    fun updateNote(note:Note)=viewModelScope.launch {
        repository.update(note)
    }
    fun addNote(note:Note)=viewModelScope.launch {
        repository.insert(note)
    }



}