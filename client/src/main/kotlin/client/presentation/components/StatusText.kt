package client.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import client.presentation.vm.state.ConnectionState

@Composable
fun StatusText(state: ConnectionState) {

    val (text, color) = when (state) {
        ConnectionState.CONNECTED -> "Connected" to Color(0xFF4CAF50)
        ConnectionState.CONNECTING -> "Connecting..." to Color(0xFFFFC107)
        ConnectionState.DISCONNECTED -> "Disconnected" to Color.Gray
        ConnectionState.ERROR -> "Error" to Color.Red
    }

    Surface(
        color = color.copy(alpha = 0.1f),
        shape = MaterialTheme.shapes.medium
    ) {
        Text(
            text = text,
            color = color,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.body2
        )
    }
}