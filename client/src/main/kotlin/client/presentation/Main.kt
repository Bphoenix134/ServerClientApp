import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import client.di.ClientModule
import client.presentation.screen.ChatScreen
import client.presentation.vm.ChatViewModel

fun main() = application {

    val viewModel = ClientModule.viewModel

    Window(
        onCloseRequest = {
            viewModel.clear()
            exitApplication()
        },
        title = "Chat Client"
    ) {
        App(viewModel)
    }
}

@Composable
fun App(viewModel: ChatViewModel) {
    MaterialTheme {
        ChatScreen(viewModel)
    }
}