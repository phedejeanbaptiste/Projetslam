package com.example.fefeslam

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fefeslam.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val flashcardQuestion = findViewById<TextView>(R.id.Question)
        val flashcardAnswer = findViewById<TextView>(R.id.Reponse)
        flashcardQuestion.setOnClickListener{
            findViewById<View>(R.id.Question).visibility= View.INVISIBLE
            findViewById<View>(R.id.Reponse).visibility= View.VISIBLE
        }

        flashcardAnswer.setOnClickListener{
            findViewById<View>(R.id.Reponse).visibility= View.VISIBLE
            findViewById<View>(R.id.Question).visibility= View.INVISIBLE
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}