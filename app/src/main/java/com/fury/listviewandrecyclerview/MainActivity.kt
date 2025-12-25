package com.fury.listviewandrecyclerview

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ... inside onCreate ...

        val listView = findViewById<ListView>(R.id.listView)

// Create data using the Data Class
        val users = listOf(
            UserModel("Arjun"),
            UserModel("Suryansh"),
            UserModel("Mayank"),
            UserModel("Aritra"),
            UserModel("Shreya"),
            UserModel("Arjun"),
            UserModel("Suryansh"),
            UserModel("Arjun"),
            UserModel("Suryansh"),
            UserModel("Mayank"),
            UserModel("Aritra"),
            UserModel("Shreya"),
            UserModel("Arjun"),
            UserModel("Suryansh")
        )



        //USING BUILD IN
        //val listView = findViewById<ListView>(R.id.listView)
        //val ad = ArrayAdapter(this, android.R.layout.simple_list_item_1, list)
        //listView.adapter = ad

        //USING CUSTOM ADAPTER
        val ad = CustomAdapter(this, users)
        listView.adapter = ad

    }
}