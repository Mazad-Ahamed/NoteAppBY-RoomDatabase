package com.example.noteapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.noteapp.Database.NoteDatabase
import com.example.noteapp.dataModel.NoteModel
import com.example.noteapp.databinding.ActivityMainBinding
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var noteDB : NoteDatabase
    private lateinit var amarlist :ArrayList<NoteModel>
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
   noteDB = NoteDatabase.initdatabase(this@MainActivity)

        binding.favbuton.setOnClickListener {
            startActivity(Intent(this, second::class.java))
        }

        getalldata()
    }
    private fun getalldata(){
        amarlist = arrayListOf()
        GlobalScope.launch {
            noteDB.notedao().getallnote().forEach { singledata ->
                amarlist.add(singledata)
            }
        }
            builtrecyclerview()

    }
    private fun builtrecyclerview(){
       binding.recyclerview.layoutManager = LinearLayoutManager(this)

        binding.recyclerview.adapter = NoteAdapter(amarlist)



    }
}