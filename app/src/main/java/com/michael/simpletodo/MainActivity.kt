package com.michael.simpletodo

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.FileUtils
import android.widget.Adapter
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.helper.widget.Carousel
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.io.File
import java.io.IOException

class MainActivity : AppCompatActivity() {
    var listOfTask = mutableListOf<String>()

    lateinit var  adapter : TaskItemAdapter


    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val onLongClickListener = object : TaskItemAdapter.OnLongClickListener {
            override fun OnItemLongClicked(position: Int) {
                listOfTask.removeAt(position)
                adapter.notifyDataSetChanged()
                saveItems()
            }

        }


     loadItems()

      val rv =  findViewById<RecyclerView>(R.id.rv)

        val addTaskChamp = findViewById<EditText>(R.id.addTaskChamp)

        adapter = TaskItemAdapter(listOfTask, onLongClickListener)
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(this)
              //adapter = TaskItemAdapter(listOfTask, onLongClickListener)
        
        findViewById<Button>(R.id.btnSend).setOnClickListener {
            val addText = addTaskChamp.text.toString();
            listOfTask.add(addText)
            adapter.notifyItemInserted(listOfTask.size - 1)
            addTaskChamp.setText("")
            saveItems()
        }



    }
    fun getDataFilr() : File {
        return File(filesDir, "data.txt")


    }

    fun loadItems(){
        try {
            listOfTask = org.apache.commons.io.FileUtils.readLines(getDataFilr(), Charsets.UTF_8)

        } catch (ioException: IOException){
            ioException.printStackTrace()
        }
    }

    fun saveItems(){
        try {
            org.apache.commons.io.FileUtils.writeLines(getDataFilr(), listOfTask)
        }   catch (ioException: IOException){
            ioException.printStackTrace()
           }
    }
}

