package com.example.q2quiz

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var playerName: String
    private lateinit var questionCounterText: TextView
    private lateinit var questionText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var optionOne: RadioButton
    private lateinit var optionTwo: RadioButton
    private lateinit var optionThree: RadioButton
    private lateinit var optionFour: RadioButton
    private lateinit var nextButton: Button

    private val questions = listOf(
        Question(
            questionText = "Which planet is known as the Red Planet?",
            options = listOf("Earth", "Mars", "Jupiter", "Venus"),
            correctAnswerIndex = 1
        ),
        Question(
            questionText = "What is the capital city of Nepal?",
            options = listOf("Kathmandu", "Pokhara", "Lalitpur", "Biratnagar"),
            correctAnswerIndex = 0
        ),
        Question(
            questionText = "How many days are there in a leap year?",
            options = listOf("364", "365", "366", "367"),
            correctAnswerIndex = 2
        ),
        Question(
            questionText = "Which language is mainly used for Android development?",
            options = listOf("Swift", "Kotlin", "Ruby", "PHP"),
            correctAnswerIndex = 1
        ),
        Question(
            questionText = "Which data structure works on FIFO order?",
            options = listOf("Stack", "Queue", "Tree", "Graph"),
            correctAnswerIndex = 1
        )
    )

    private var currentQuestionIndex = 0
    private var score = 0

    private val resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                setResult(Activity.RESULT_OK, result.data)
                finish()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logLifecycle("onCreate")
        setContentView(R.layout.activity_quiz)

        playerName = intent.getStringExtra(WelcomeActivity.EXTRA_PLAYER_NAME).orEmpty()
        currentQuestionIndex = savedInstanceState?.getInt(KEY_CURRENT_QUESTION) ?: 0
        score = savedInstanceState?.getInt(KEY_SCORE) ?: 0

        questionCounterText = findViewById(R.id.tvQuestionCounter)
        questionText = findViewById(R.id.tvQuestionText)
        radioGroup = findViewById(R.id.radioGroupOptions)
        optionOne = findViewById(R.id.rbOptionOne)
        optionTwo = findViewById(R.id.rbOptionTwo)
        optionThree = findViewById(R.id.rbOptionThree)
        optionFour = findViewById(R.id.rbOptionFour)
        nextButton = findViewById(R.id.btnNext)

        findViewById<TextView>(R.id.tvPlayerName).text =
            getString(R.string.quiz_for_player, playerName)

        nextButton.setOnClickListener {
            if (radioGroup.checkedRadioButtonId == -1) {
                Toast.makeText(this, R.string.select_option_message, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            checkAnswer()
            if (currentQuestionIndex == questions.lastIndex) {
                openResultScreen()
            } else {
                currentQuestionIndex++
                showQuestion()
            }
        }

        showQuestion()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CURRENT_QUESTION, currentQuestionIndex)
        outState.putInt(KEY_SCORE, score)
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

    private fun showQuestion() {
        val question = questions[currentQuestionIndex]
        questionCounterText.text = getString(
            R.string.question_counter_format,
            currentQuestionIndex + 1,
            questions.size
        )
        questionText.text = question.questionText
        optionOne.text = question.options[0]
        optionTwo.text = question.options[1]
        optionThree.text = question.options[2]
        optionFour.text = question.options[3]
        radioGroup.clearCheck()

        nextButton.text = if (currentQuestionIndex == questions.lastIndex) {
            getString(R.string.submit)
        } else {
            getString(R.string.next)
        }
    }

    private fun checkAnswer() {
        val selectedIndex = when (radioGroup.checkedRadioButtonId) {
            R.id.rbOptionOne -> 0
            R.id.rbOptionTwo -> 1
            R.id.rbOptionThree -> 2
            R.id.rbOptionFour -> 3
            else -> -1
        }

        if (selectedIndex == questions[currentQuestionIndex].correctAnswerIndex) {
            score++
        }
    }

    private fun openResultScreen() {
        val resultIntent = Intent(this, ResultActivity::class.java).apply {
            putExtra(WelcomeActivity.EXTRA_PLAYER_NAME, playerName)
            putExtra(WelcomeActivity.EXTRA_SCORE, score)
            putExtra(WelcomeActivity.EXTRA_TOTAL_QUESTIONS, questions.size)
        }
        resultLauncher.launch(resultIntent)
    }

    private fun logLifecycle(event: String) {
        Log.d(TAG, "QuizActivity -> $event")
    }

    companion object {
        private const val TAG = "QuizLifecycle"
        private const val KEY_CURRENT_QUESTION = "key_current_question"
        private const val KEY_SCORE = "key_score"
    }
}
