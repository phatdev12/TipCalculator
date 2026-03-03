package lab.phatdev.skibidi

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    val state = rememberWindowState(
        size = DpSize(400.dp, 700.dp)
    )
    Window(
        onCloseRequest = ::exitApplication,
        title = "skibidi",
        state = state
    ) {
        App()
    }
}