package com.example.campusconnect

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FlashcardDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flashcard_detail)

        val question = intent.getStringExtra("question")
        val answer = intent.getStringExtra("answer")

        findViewById<TextView>(R.id.detailQuestion).text =
            question ?: "No question available"

        findViewById<TextView>(R.id.detailAnswer).text =
            answer ?: "No answer available"

        findViewById<Button>(R.id.btnDetailBack).setOnClickListener {
            finish()
        }
    }
}
