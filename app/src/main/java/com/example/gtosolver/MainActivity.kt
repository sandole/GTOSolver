package com.example.gtosolver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gtosolver.ui.components.ActionHistoryBar
import com.example.gtosolver.ui.components.ActionInputButtons
import com.example.gtosolver.ui.components.GtoMatrixGrid
import com.example.gtosolver.ui.theme.GTOSolverTheme
import com.example.gtosolver.viewmodel.HandRangeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GTOSolverTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel: HandRangeViewModel = viewModel()
                    val uiState by viewModel.uiState.collectAsState()

                    Column(modifier = Modifier.padding(innerPadding)) {
                        Text(
                            text = "GTO Solver - ${uiState.gameState.gameType}",
                            modifier = Modifier.padding(16.dp),
                            style = androidx.compose.material3.MaterialTheme.typography.headlineSmall
                        )
                        
                        ActionHistoryBar(history = uiState.gameState.actionHistory)
                        
                        GtoMatrixGrid(
                            matrix = uiState.matrix,
                            modifier = Modifier.weight(1f)
                        )
                        
                        ActionInputButtons(
                            currentPosition = uiState.gameState.currentPosition,
                            actionCount = uiState.gameState.actionHistory.size,
                            onActionClick = { actionType ->
                                viewModel.onActionSelected(actionType)
                            },
                            onResetClick = {
                                viewModel.resetGame()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GTOSolverTheme {
        Greeting("Android")
    }
}
