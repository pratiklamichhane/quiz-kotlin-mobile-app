package com.example.q2quiz

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    private lateinit var playerName: String
    private var score: Int = 0
    private var totalQuestions: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logLifecycle("onCreate")
        setContentView(R.layout.activity_result)

        playerName = intent.getStringExtra(WelcomeActivity.EXTRA_PLAYER_NAME).orEmpty()
        score = intent.getIntExtra(WelcomeActivity.EXTRA_SCORE, 0)
        totalQuestions = intent.getIntExtra(WelcomeActivity.EXTRA_TOTAL_QUESTIONS, 0)

        val scoreText: TextView = findViewById(R.id.tvScore)
        val messageText: TextView = findViewById(R.id.tvResultMessage)
        val retryButton: Button = findViewById(R.id.btnRetry)

        scoreText.text = getString(R.string.score_format, playerName, score, totalQuestions)
        messageText.text = buildMessage()

        retryButton.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra(WelcomeActivity.EXTRA_PLAYER_NAME, playerName)
                putExtra(WelcomeActivity.EXTRA_SCORE, score)
                putExtra(WelcomeActivity.EXTRA_TOTAL_QUESTIONS, totalQuestions)
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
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

    private fun buildMessage(): String {
        val percent = if (totalQuestions == 0) 0 else (score * 100) / totalQuestions
        return when {
            percent >= 80 -> getString(R.string.excellent_message, playerName)
            percent >= 50 -> getString(R.string.good_message, playerName)
            else -> getString(R.string.try_again_message, playerName)
        }
    }

    private fun logLifecycle(event: String) {
        Log.d(TAG, "ResultActivity -> $event")
    }

    companion object {
        private const val TAG = "QuizLifecycle"
    }
}
