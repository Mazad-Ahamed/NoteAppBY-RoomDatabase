package com.example.noteapp.Dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.noteapp.dataModel.NoteModel
@Dao
interface NoteDao {
    @Query("SELECT * FROM note_table ")
    fun getallnote(): List<NoteModel>

    @Query("SELECT * FROM note_table WHERE titel LIKE :amartitle LIMIT 5")
    fun grtallbytitle(amartitle : String): List<NoteModel>

    @Insert
    fun insert(note : NoteModel)

    @Delete
    fun delete(note : NoteModel)
}