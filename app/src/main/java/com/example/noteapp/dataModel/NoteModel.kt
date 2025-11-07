package com.example.noteapp.dataModel

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity("note_table")
data class NoteModel(
    @PrimaryKey(autoGenerate = true) val id :Int ?,

    val titel : String?,
    val description : String?,
)
