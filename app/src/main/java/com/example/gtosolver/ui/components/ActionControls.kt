package com.example.gtosolver.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gtosolver.model.ActionType
import com.example.gtosolver.model.PlayerAction
import com.example.gtosolver.model.Position

@Composable
fun ActionHistoryBar(history: List<PlayerAction>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(history) { action ->
            ActionChip(action)
        }
    }
}

@Composable
fun ActionChip(action: PlayerAction) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(action.actionType.color.copy(alpha = 0.2f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = action.position.name,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = action.actionType.color
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = action.actionType.name,
            fontSize = 12.sp,
            color = Color.DarkGray
        )
    }
}

@Composable
fun ActionInputButtons(
    currentPosition: Position,
    actionCount: Int,
    onActionClick: (ActionType) -> Unit,
    onResetClick: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (actionCount < 6) "Current Actor: ${currentPosition.name}" else "Hand Finished",
                style = MaterialTheme.typography.titleMedium,
                color = if (actionCount < 6) Color.Unspecified else Color.Gray
            )
            
            Text(
                text = "Reset",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onResetClick() }
                    .padding(8.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ActionType.entries.forEach { type ->
                Button(
                    onClick = { onActionClick(type) },
                    modifier = Modifier.weight(1f),
                    enabled = actionCount < 6,
                    colors = ButtonDefaults.buttonColors(containerColor = type.color)
                ) {
                    Text(type.name, fontSize = 10.sp)
                }
            }
        }
    }
}
