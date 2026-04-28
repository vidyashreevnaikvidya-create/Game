package com.example.game

object GameManager {

    val leaderboard = mutableListOf<Player>()

    fun getPlayer(name: String): Player {
        return leaderboard.find { it.name == name }
            ?: Player(name).also { leaderboard.add(it) }
    }
}