package com.example.bookreviewapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.bookreviews.R

class DetailedViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailedview)

        val txtOutput = findViewById<TextView>(R.id.txtOutput)
        val btnShowBooks = findViewById<Button>(R.id.btnShowBooks)
        val btnAverage = findViewById<Button>(R.id.btnAverage)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val titles = intent.getStringArrayListExtra("titles") ?: arrayListOf()
        val authors = intent.getStringArrayListExtra("authors") ?: arrayListOf()
        val ratings = intent.getIntegerArrayListExtra("ratings") ?: arrayListOf()
        val comments = intent.getStringArrayListExtra("comments") ?: arrayListOf()

        btnShowBooks.setOnClickListener {
            var output = ""

            for (i in titles.indices) {
                output += "Title: ${titles[i]}\n"
                output += "Author: ${authors[i]}\n"
                output += "Rating: ${ratings[i]}\n"
                output += "Comment: ${comments[i]}\n\n"
            }

            txtOutput.text = output
        }

        btnAverage.setOnClickListener {
            var total = 0

            for (rating in ratings) {
                total += rating
            }

            val average =
                if (ratings.isNotEmpty()) total.toDouble() / ratings.size else 0.0

            txtOutput.text = "Average Rating: %.2f".format(average)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}

class Detailedview {

}
