package com.example.notesapp.adaptor


import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.Note
import com.example.notesapp.R


class NoteAdaptor(val context: Context,val noteList: MutableList<Note>): RecyclerView.Adapter<NoteAdaptor.NoteViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        return NoteViewHolder(LayoutInflater.from(context).inflate(R.layout.note_item,parent,false))
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        val note=noteList[position]
        holder.textTitle.text=note.title
        holder.textDescription.text=note.description
        holder.textPriority.text=note.priority.toString()
    }

    override fun getItemCount(): Int =noteList.size

    inner class NoteViewHolder(view: View): RecyclerView.ViewHolder(view)
    {
         val textTitle=view.findViewById<TextView>(R.id.text_view_title)
         val textDescription=view.findViewById<TextView>(R.id.text_view_description)
         val textPriority=view.findViewById<TextView>(R.id.text_view_priority)
    }
}