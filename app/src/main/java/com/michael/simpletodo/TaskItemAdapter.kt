package com.michael.simpletodo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter

class TaskItemAdapter (val listOfItems: List<String>, val longClickListener: OnLongClickListener) : Adapter<TaskItemAdapter.ViewHolder>() {

    interface OnLongClickListener{
        fun OnItemLongClicked(position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val context = parent.context
        val inflater = LayoutInflater.from(context)
        // Inflate the custom layout
        val contactView = inflater.inflate(R.layout.item_list, parent, false)
        // Return a new holder instance
        return ViewHolder(contactView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

//        // Get the data model based on position
//        val contact: Contact = mContacts.get(position)
//        // Set item views based on your views and data model
//        val textView = ViewHolder.textView
//        textView.setText(contact.name)
//        val button = viewHolder.messageButton
//        button.text = if (contact.isOnline) "Message" else "Offline"
//        button.isEnabled = contact.isOnline

        val item = listOfItems.get(position)
        holder.textView.text =item
    }

    override fun getItemCount(): Int {
      return listOfItems.size

    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
     val textView: TextView

       init {
        textView = itemView.findViewById(R.id.txt)
               itemView.setOnLongClickListener {
               longClickListener.OnItemLongClicked(adapterPosition)

               true
           }

       }

    }


}