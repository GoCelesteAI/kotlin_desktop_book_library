import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import org.koin.compose.KoinApplication

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Book Library",
        state = rememberWindowState(size = DpSize(900.dp, 600.dp)),
    ) {
        KoinApplication(application = { modules(dataModule, uiModule) }) {
            MaterialTheme(colorScheme = darkColorScheme()) {
                AppContent()
            }
        }
    }
}
