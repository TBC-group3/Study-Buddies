package com.example.campusconnect

import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject
import android.content.Intent

class SecondActivity : AppCompatActivity() {

    private lateinit var questionInput: EditText
    private lateinit var answerInput: EditText
    private lateinit var flashcardList: LinearLayout

    private val preferences by lazy {
        getSharedPreferences("flashcards", MODE_PRIVATE)
    }

    data class Flashcard(
        val id: Long,
        val question: String,
        val answer: String
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        questionInput = findViewById(R.id.editQuestion)
        answerInput = findViewById(R.id.editAnswer)
        flashcardList = findViewById(R.id.flashcardList)

        findViewById<Button>(R.id.btnSaveFlashcard)
            .setOnClickListener {
                saveFlashcard()
            }

        findViewById<Button>(R.id.btnBack)
            .setOnClickListener {
                finish()
            }

        displayFlashcards()
    }

    private fun saveFlashcard() {
        val question = questionInput.text.toString().trim()
        val answer = answerInput.text.toString().trim()

        if (question.isEmpty()) {
            questionInput.error = "Enter a question"
            return
        }

        if (answer.isEmpty()) {
            answerInput.error = "Enter an answer"
            return
        }

        val cards = loadFlashcards().toMutableList()

        cards.add(
            Flashcard(
                System.currentTimeMillis(),
                question,
                answer
            )
        )

        saveFlashcards(cards)

        questionInput.text.clear()
        answerInput.text.clear()

        Toast.makeText(
            this,
            "Flashcard saved!",
            Toast.LENGTH_SHORT
        ).show()

        displayFlashcards()
    }

    private fun deleteFlashcard(id: Long) {
        val cards = loadFlashcards().filterNot {
            it.id == id
        }

        saveFlashcards(cards)
        displayFlashcards()

        Toast.makeText(
            this,
            "Flashcard deleted",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun displayFlashcards() {
        flashcardList.removeAllViews()

        val cards = loadFlashcards()

        if (cards.isEmpty()) {
            val emptyMessage = TextView(this).apply {
                text = "No flashcards yet. Create your first one!"
                textSize = 16f
                gravity = Gravity.CENTER
                setPadding(16, 24, 16, 24)
            }

            flashcardList.addView(emptyMessage)
            return
        }

        cards.forEach { card ->
            val container = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)
                setBackgroundResource(
                    android.R.drawable.dialog_holo_light_frame
                )
            }

            container.setOnClickListener {
                val intent = Intent(this, FlashcardDetailActivity::class.java)

                intent.putExtra("question", card.question)
                intent.putExtra("answer", card.answer)

                startActivity(intent)
            }

            val question = TextView(this).apply {
                text = "Q: ${card.question}"
                textSize = 18f
                setTypeface(
                    null,
                    android.graphics.Typeface.BOLD
                )
            }

            val answer = TextView(this).apply {
                text = "A: ${card.answer}"
                textSize = 16f
                setPadding(0, 12, 0, 12)
            }

            val deleteButton = Button(this).apply {
                text = "Delete"

                setOnClickListener {
                    AlertDialog.Builder(this@SecondActivity)
                        .setTitle("Delete Flashcard")
                        .setMessage(
                            "Are you sure you want to delete this flashcard?"
                        )
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Delete") { _, _ ->
                            deleteFlashcard(card.id)
                        }
                        .show()
                }
            }

            container.addView(question)
            container.addView(answer)
            container.addView(deleteButton)

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )

            params.bottomMargin = 16
            flashcardList.addView(container, params)
        }
    }

    private fun loadFlashcards(): List<Flashcard> {
        val json = preferences.getString(
            "saved_flashcards",
            "[]"
        ) ?: "[]"

        return try {
            val array = JSONArray(json)

            buildList {
                for (i in 0 until array.length()) {
                    val item = array.getJSONObject(i)

                    add(
                        Flashcard(
                            item.getLong("id"),
                            item.getString("question"),
                            item.getString("answer")
                        )
                    )
                }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveFlashcards(cards: List<Flashcard>) {
        val array = JSONArray()

        cards.forEach { card ->
            val item = JSONObject()

            item.put("id", card.id)
            item.put("question", card.question)
            item.put("answer", card.answer)

            array.put(item)
        }

        preferences.edit()
            .putString("saved_flashcards", array.toString())
            .apply()
    }
}
