package com.example.movieapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


private var TextView.adapter: ArrayAdapter<String>
    get() {
        TODO()
    }
    set(value) {}

class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnAddMovie=findViewById<Button>(R.id.btnAddMovie)
        val btnViewReviews=findViewById<Button>(R.id.btnViewReviews)
        val MovieList=findViewById<TextView>(R.id.MovieList)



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

        val Ratings = intArrayOf(
            4,
            4,
            3,
            4,
            4,
            4,
            5



        )
        val reviews= arrayOf(
            "This is not only grand entertainment,but an emotional and intellectual experience to rival any in cinema.",
            "Based on the book by Cressida Cowell, the movie from writer-director Dean Dubois is funny, well-drawn and imaginatively structured so that adults need have no fear about taking the kids to it.",
            "Burnished 1980s blockbuster nostalgia as Tom Cruise and producer Jerry Bruckheimer prove they can still make ’em like they used to. Strap in for the thrillingly real aerial dog fights",
            "Perfect Film! Simply a Masterpiece!",
            "It is engrossing,suspenseful,has a personality all of its own and absolutely stands the test of time",
            "Actually captures the sensation of getting absorbed in a comic book.",
            "This magnificent multigenerational mafia drama represents a benchmark not just in crime movies but in world cinema as a whole."
        )
        val MovieListview= StringBuilder()
        for (i in MovieDetails.indices) {
            println("Product: ${MovieDetails[i]}, Price: $${Directors[i]}")
            MovieList.text= MovieListview.toString()


            }






        val adapter = ArrayAdapter(
            this,
            R.layout.activity_main_screen, // Custom layout
            R.id.MovieList,      // TextView ID in the custom layout
            MovieDetails
        )
        MovieList.adapter = adapter


        btnAddMovie.setOnClickListener{
            Toast.makeText(this, MovieDetails.joinToString(", "), Toast.LENGTH_SHORT).show()


        }
        btnViewReviews.setOnClickListener {  }
            Toast.makeText(this, reviews.joinToString (",") ,Toast.LENGTH_SHORT).show()

        }




    }




