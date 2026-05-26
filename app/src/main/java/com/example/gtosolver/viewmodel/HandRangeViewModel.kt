package com.example.gtosolver.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gtosolver.model.ActionType
import com.example.gtosolver.model.HandCombination
import com.example.gtosolver.model.Rank
import com.example.gtosolver.model.StrategyAction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

import com.example.gtosolver.model.*

data class MatrixCellState(
    val hand: HandCombination,
    val strategies: List<StrategyAction>
)

data class HandRangeState(
    val gameState: GameState = GameState(),
    val matrix: List<List<MatrixCellState>> = emptyList()
)

class HandRangeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HandRangeState())
    val uiState: StateFlow<HandRangeState> = _uiState.asStateFlow()

    init {
        updateMatrix()
    }

    fun onActionSelected(actionType: ActionType, amount: Double? = null) {
        val currentState = _uiState.value.gameState
        if (currentState.actionHistory.size >= 6) return

        val newAction = PlayerAction(currentState.currentPosition, actionType, amount)
        val newHistory = currentState.actionHistory + newAction
        
        // Logic to determine next position
        val nextPos = getNextPosition(currentState.currentPosition)
        
        val newGameState = currentState.copy(
            actionHistory = newHistory,
            currentPosition = nextPos,
            potSize = currentState.potSize + (amount ?: 0.0)
        )
        
        _uiState.value = _uiState.value.copy(gameState = newGameState)
        updateMatrix()
    }

    fun resetGame() {
        _uiState.value = HandRangeState()
        updateMatrix()
    }

    private fun getNextPosition(current: Position): Position {
        val positions = Position.entries
        val nextIndex = (current.ordinal + 1) % positions.size
        return positions[nextIndex]
    }

    private fun updateMatrix() {
        val ranks = Rank.entries.reversed()
        val size = ranks.size
        
        // For demo: Change strategy based on number of actions
        val historySize = _uiState.value.gameState.actionHistory.size
        
        val newMatrix = List(size) { row ->
            List(size) { col ->
                val standardHand = if (row < col) {
                    HandCombination(ranks[row], ranks[col], true)
                } else if (row > col) {
                    HandCombination(ranks[col], ranks[row], false)
                } else {
                    HandCombination(ranks[row], ranks[col], false)
                }

                // Mock logic: Tighter range as more actions occur
                val strength = (ranks[row].value + ranks[col].value)
                val threshold = 16 + (historySize * 2)
                
                val strategies = when {
                    strength >= threshold + 4 -> listOf(StrategyAction(ActionType.RAISE, 1.0f))
                    strength >= threshold -> listOf(StrategyAction(ActionType.CALL, 1.0f))
                    else -> listOf(StrategyAction(ActionType.FOLD, 1.0f))
                }
                
                MatrixCellState(standardHand, strategies)
            }
        }
        _uiState.value = _uiState.value.copy(matrix = newMatrix)
    }
}
