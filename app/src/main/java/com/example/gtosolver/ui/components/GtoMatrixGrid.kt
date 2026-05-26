package com.example.gtosolver.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gtosolver.viewmodel.MatrixCellState
import com.example.gtosolver.model.StrategyAction

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@Composable
fun GtoMatrixGrid(
    matrix: List<List<MatrixCellState>>,
    modifier: Modifier = Modifier
) {
    val flatMatrix = matrix.flatten()
    
    LazyVerticalGrid(
        columns = GridCells.Fixed(13),
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .padding(4.dp),
        userScrollEnabled = false
    ) {
        items(flatMatrix) { cell ->
            MatrixCell(
                cell = cell,
                modifier = Modifier.aspectRatio(1f)
            )
        }
    }
}

@Composable
fun MatrixCell(
    cell: MatrixCellState,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .border(0.2.dp, Color.White.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        // Strategy visualization
        StrategyBackground(cell.strategies)
        
        Text(
            text = cell.hand.label,
            fontSize = 7.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Composable
fun StrategyBackground(strategies: List<StrategyAction>) {
    Column(modifier = Modifier.fillMaxSize()) {
        strategies.forEach { strategy ->
            if (strategy.frequency > 0) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(strategy.frequency)
                        .background(strategy.actionType.color)
                )
            }
        }
    }
}
