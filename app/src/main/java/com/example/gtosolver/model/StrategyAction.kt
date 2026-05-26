package com.example.gtosolver.model

import androidx.compose.ui.graphics.Color

enum class ActionType(val color: Color) {
    FOLD(Color(0xFF2196F3)), // Blue
    CALL(Color(0xFF4CAF50)), // Green
    RAISE(Color(0xFFF44336)), // Red
    BET(Color(0xFFF44336))    // Red
}

data class StrategyAction(
    val actionType: ActionType,
    val frequency: Float // 0.0 to 1.0
)
