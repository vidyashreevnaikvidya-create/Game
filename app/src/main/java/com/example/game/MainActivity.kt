package com.example.game

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnP1: Button
    private lateinit var btnP2: Button
    private lateinit var btnStart: Button
    private lateinit var btnBoard: Button

    private lateinit var txtP1Name: TextView
    private lateinit var txtP2Name: TextView
    private lateinit var txtP1Score: TextView
    private lateinit var txtP2Score: TextView
    private lateinit var txtTimer: TextView

    private var p1Score = 0
    private var p2Score = 0
    private var isGameRunning = false
    private var timer: CountDownTimer? = null

    private lateinit var player1: Player
    private lateinit var player2: Player

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupPlayers()
        setupClicks()
    }

    private fun initViews() {
        btnP1 = findViewById(R.id.btn_player1)
        btnP2 = findViewById(R.id.btn_player2)
        btnStart = findViewById(R.id.btn_start_game)
        btnBoard = findViewById(R.id.btn_leaderboard)

        txtP1Name = findViewById(R.id.txt_player1_name)
        txtP2Name = findViewById(R.id.txt_player2_name)
        txtP1Score = findViewById(R.id.txt_player1_score)
        txtP2Score = findViewById(R.id.txt_player2_score)
        txtTimer = findViewById(R.id.txt_timer)
    }

    private fun setupPlayers() {
        val name1 = intent.getStringExtra("P1") ?: "Player 1"
        val name2 = intent.getStringExtra("P2") ?: "Player 2"

        txtP1Name.text = name1
        txtP2Name.text = name2

        btnP1.text = name1
        btnP2.text = name2

        // ✅ Clean way using GameManager
        player1 = GameManager.getPlayer(name1)
        player2 = GameManager.getPlayer(name2)
    }

    private fun setupClicks() {

        btnStart.setOnClickListener {
            if (isGameRunning) stopGame() else startGame()
        }

        btnP1.setOnClickListener {
            if (isGameRunning) {
                p1Score++
                txtP1Score.text = p1Score.toString()
            }
        }

        btnP2.setOnClickListener {
            if (isGameRunning) {
                p2Score++
                txtP2Score.text = p2Score.toString()
            }
        }

        btnBoard.setOnClickListener {
            startActivity(Intent(this, LeaderBoardActivity::class.java))
        }
    }

    private fun startGame() {
        p1Score = 0
        p2Score = 0

        txtP1Score.text = "0"
        txtP2Score.text = "0"

        isGameRunning = true
        toggleButtons(true)

        btnStart.text = "Stop Game"

        timer?.cancel()

        timer = object : CountDownTimer(10000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                txtTimer.text = (millisUntilFinished / 1000).toString()
            }

            override fun onFinish() {
                finishGame()
            }
        }.start()
    }

    private fun stopGame() {
        timer?.cancel()
        finishGame()
    }

    private fun finishGame() {
        isGameRunning = false
        toggleButtons(false)

        btnStart.text = "Start Game"
        txtTimer.text = "0"

        val result = when {
            p1Score > p2Score -> {
                player1.score++
                "${player1.name} Wins!"
            }
            p2Score > p1Score -> {
                player2.score++
                "${player2.name} Wins!"
            }
            else -> "It's a Draw!"
        }

        GameManager.leaderboard.sortByDescending { it.score }

        showResult(result)
    }

    private fun toggleButtons(enable: Boolean) {
        btnP1.isEnabled = enable
        btnP2.isEnabled = enable
    }

    private fun showResult(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Game Over")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onDestroy() {
        timer?.cancel()
        super.onDestroy()
    }
}