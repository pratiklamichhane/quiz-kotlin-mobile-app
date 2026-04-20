package com.example.q2quiz

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var lastResultText: TextView

    private val quizLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                val playerName = data?.getStringExtra(EXTRA_PLAYER_NAME).orEmpty()
                val score = data?.getIntExtra(EXTRA_SCORE, 0) ?: 0
                val totalQuestions = data?.getIntExtra(EXTRA_TOTAL_QUESTIONS, 0) ?: 0

                if (playerName.isNotBlank()) {
                    nameInput.setText(playerName)
                }

                lastResultText.text = getString(
                    R.string.last_score_format,
                    playerName,
                    score,
                    totalQuestions
                )
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logLifecycle("onCreate")
        setContentView(R.layout.activity_welcome)

        nameInput = findViewById(R.id.etPlayerName)
        lastResultText = findViewById(R.id.tvLastResult)
        val startQuizButton: Button = findViewById(R.id.btnStartQuiz)

        startQuizButton.setOnClickListener {
            val playerName = nameInput.text.toString().trim()
            if (playerName.isBlank()) {
                nameInput.error = getString(R.string.enter_name_error)
                return@setOnClickListener
            }

            val intent = Intent(this, QuizActivity::class.java).apply {
                putExtra(EXTRA_PLAYER_NAME, playerName)
            }
            quizLauncher.launch(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        logLifecycle("onStart")
    }

    override fun onResume() {
        super.onResume()
        logLifecycle("onResume")
    }

    override fun onPause() {
        super.onPause()
        logLifecycle("onPause")
    }

    override fun onStop() {
        super.onStop()
        logLifecycle("onStop")
    }

    override fun onRestart() {
        super.onRestart()
        logLifecycle("onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        logLifecycle("onDestroy")
    }

    private fun logLifecycle(event: String) {
        Log.d(TAG, "WelcomeActivity -> $event")
    }

    companion object {
        private const val TAG = "QuizLifecycle"
        const val EXTRA_PLAYER_NAME = "extra_player_name"
        const val EXTRA_SCORE = "extra_score"
        const val EXTRA_TOTAL_QUESTIONS = "extra_total_questions"
    }
}
