package client.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import client.presentation.components.StatusText
import client.presentation.vm.ChatViewModel
import client.presentation.vm.state.ConnectionState
import utils.formatTime

@Composable
fun ChatScreen(viewModel: ChatViewModel) {

    val state = viewModel.state.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            elevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Chat Client",
                        style = MaterialTheme.typography.h6
                    )

                    StatusText(state.connectionState)
                }

                if (state.connectionState != ConnectionState.CONNECTED) {

                    OutlinedTextField(
                        value = state.ip,
                        onValueChange = viewModel::onIpChange,
                        label = { Text("IP Address") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = Color.Black,
                            unfocusedBorderColor = Color.Gray,
                            focusedLabelColor = Color.Black,
                            cursorColor = Color.Black
                        )
                    )

                    OutlinedTextField(
                        value = state.port,
                        onValueChange = viewModel::onPortChange,
                        label = { Text("Port") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = Color.Black,
                            unfocusedBorderColor = Color.Gray,
                            focusedLabelColor = Color.Black,
                            cursorColor = Color.Black
                        )
                    )

                    Button(
                        onClick = { viewModel.connect() },
                        enabled = state.connectionState != ConnectionState.CONNECTING,
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            when (state.connectionState) {
                                ConnectionState.CONNECTING -> "Connecting..."
                                else -> "Connect"
                            }
                        )
                    }
                }

                else {

                    OutlinedTextField(
                        value = state.message,
                        onValueChange = viewModel::onTextChange,
                        label = { Text("Message") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = Color.Black,
                            unfocusedBorderColor = Color.Gray,
                            focusedLabelColor = Color.Black,
                            cursorColor = Color.Black
                        )
                    )

                    Button(
                        onClick = { viewModel.send() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.Black,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Send")
                    }

                    Button(
                        onClick = { viewModel.disconnect() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.Black,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Disconnect")
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        items(state.messages) { msg ->
                            Text(
                                text = "[${formatTime(msg.timestamp)}] ${msg.clientId ?: "unknown"}: ${msg.message}",
                                style = MaterialTheme.typography.body2,
                                modifier = Modifier.padding(4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}