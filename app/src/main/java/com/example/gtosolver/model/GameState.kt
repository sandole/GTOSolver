package com.example.gtosolver.model

enum class Street {
    PREFLOP, FLOP, TURN, RIVER
}

data class PlayerAction(
    val position: Position,
    val actionType: ActionType,
    val amount: Double? = null
)

data class GameState(
    val gameType: String = "6-Max Cash",
    val street: Street = Street.PREFLOP,
    val potSize: Double = 1.5, // 0.5 + 1.0 (SB + BB)
    val actionHistory: List<PlayerAction> = emptyList(),
    val currentPosition: Position = Position.UTG,
    val boardCards: List<Card> = emptyList()
)
