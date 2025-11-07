package com.example.noteapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.dataModel.NoteModel
import com.example.noteapp.databinding.ItemListBinding

class NoteAdapter(private val notelist :ArrayList<NoteModel>): RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {
    class NoteViewHolder (val binding: ItemListBinding): RecyclerView.ViewHolder(binding.root){

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteAdapter.NoteViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteAdapter.NoteViewHolder, position: Int) {
        val note = notelist[position]
        with(holder.binding){
            tvTitle.text=note.titel
            tvDescription.text=note.description
        }
    }

    override fun getItemCount(): Int {
        return notelist.size

    }
}