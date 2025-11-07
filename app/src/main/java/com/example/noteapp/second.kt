package com.example.noteapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.noteapp.Database.NoteDatabase
import com.example.noteapp.dataModel.NoteModel
import com.example.noteapp.databinding.ActivitySecondBinding
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class second : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private lateinit var noteDB : NoteDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        noteDB = NoteDatabase.initdatabase(this)

        binding.buttonSave.setOnClickListener {
            val title = binding.editTextTitle.text.toString()
            val des = binding.editTextDescription.text.toString()
            val myobject = NoteModel(null,title,des)
            GlobalScope.launch {
                noteDB.notedao().insert(myobject)
            }
                startActivity(Intent(this, MainActivity::class.java))

        }
    }
}