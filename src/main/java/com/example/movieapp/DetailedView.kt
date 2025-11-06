package com.example.movieapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedView : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //declare variables
        val MovieList2 =findViewById<TextView>(R.id.MovieList2)
        val btnExit1=findViewById<Button>(R.id.btnExit1)
        val btnMain=findViewById<Button>(R.id.btnMain)




      //declare arrays
        val  MovieDetails = arrayListOf(
            "Finding Nemo",
            "How to Train Your Dragon",
            "Top Gun:Maverick",
            "Parasite",
            "The Terminator",
            "Spider-Man:Into the Spider-Verse",
            "The Godfather"

        )
        val Directors = arrayOf(
            "Andrew Stanton",
            "Christopher Sanders",
            "Joseph Konsinski",
            "Bong Joon Ho",
            "James Cameron",
            "Bob Persichetti",
            "Francis Ford coppola"

        )

        btnMain.setOnClickListener {
            val intent = Intent(this, MainScreen::class.java)
            startActivity(intent)

        }
        btnExit1.setOnClickListener {
            finishAffinity()
        }

    }
}