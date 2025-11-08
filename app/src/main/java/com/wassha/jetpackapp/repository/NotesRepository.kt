package com.wassha.jetpackapp.repository

import androidx.lifecycle.LiveData
import com.wassha.jetpackapp.room.Note
import com.wassha.jetpackapp.room.NoteDao

class NotesRepository(private val noteDao: NoteDao) {

    val allNotes : LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insertNote(note: Note){
        return noteDao.insert(note)
    }

}