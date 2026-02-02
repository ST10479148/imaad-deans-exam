package com.example.bookreviewapp

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

import com.example.bookreviews.R
import kotlin.jvm.java
import kotlin.reflect.KClass



class MainActivity : AppCompatActivity() {

    // Parallel arrays
    private val bookTitles = ArrayList<String>()
    private val bookAuthors = ArrayList<String>()
    private val bookRatings = ArrayList<Int>()
    private val bookComments = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAddBook = findViewById<Button>(R.id.btnAddBook)
        val btnViewDetails = findViewById<Button>(R.id.btnViewDetails)
        val btnExit = findViewById<Button>(R.id.btnExit)

        btnAddBook.setOnClickListener {
            addBook()
        }

        btnViewDetails.setOnClickListener {
            val intent = Intent(this, Detailedview::class.java)
            intent.putStringArrayListExtra("titles", bookTitles)
            intent.putStringArrayListExtra("authors", bookAuthors)
            intent.putIntegerArrayListExtra("ratings", bookRatings)
            intent.putStringArrayListExtra("comments", bookComments)
            startActivity(intent)
        }

        btnExit.setOnClickListener {
            finish()
        }
    }

    //  Add book function
    private fun addBook() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_book, null)

        val edtTitle = dialogView.findViewById<EditText>(R.id.edtTitle)
        val edtAuthor = dialogView.findViewById<EditText>(R.id.edtAuthor)
        val edtRating = dialogView.findViewById<EditText>(R.id.edtRating)
        val edtComment = dialogView.findViewById<EditText>(R.id.edtComment)

        AlertDialog.Builder(this)
            .setTitle("Add Book Review")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->

                val title = edtTitle.text.toString()
                val author = edtAuthor.text.toString()
                val rating = edtRating.text.toString().toIntOrNull()
                val comment = edtComment.text.toString()

                if (title.isEmpty() || author.isEmpty() || rating == null || rating !in 1..5) {
                    Toast.makeText(this, "Please enter valid details", Toast.LENGTH_SHORT).show()
                } else {
                    bookTitles.add(title)
                    bookAuthors.add(author)
                    bookRatings.add(rating)
                    bookComments.add(comment)

                    Toast.makeText(this, "Book added successfully", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}


