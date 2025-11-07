package com.example.noteapp.Database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.noteapp.Dao.NoteDao
import com.example.noteapp.dataModel.NoteModel

@Database([NoteModel::class], version = 1)
abstract class NoteDatabase: RoomDatabase() {
    abstract fun notedao() : NoteDao

    companion object {
        var INTANCE: NoteDatabase? = null
        fun initdatabase(context: Context): NoteDatabase {
            return INTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "note_database"
                ).build()
                INTANCE = instance
                instance
            }


        }

    }
}