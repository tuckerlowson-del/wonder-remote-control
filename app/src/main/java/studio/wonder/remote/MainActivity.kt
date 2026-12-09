package studio.wonder.remote

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    private val screenCapture = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            startForegroundService(Intent(this, ScreenShareService::class.java).apply {
                putExtra("resultCode", result.resultCode)
                putExtra("projectionData", result.data)
            })
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val enableBackground: () -> Unit = { startForegroundService(Intent(this, PresenceService::class.java)); Unit }
                    val disableBackground: () -> Unit = { stopService(Intent(this, PresenceService::class.java)); Unit }
                    if (BuildConfig.APP_ROLE == "companion") CompanionHome(
                        onStartShare = {
                            val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
                            screenCapture.launch(manager.createScreenCaptureIntent())
                        },
                        onEnableBackground = enableBackground,
                        onDisableBackground = disableBackground
                    ) else ControllerHome(
                        onEnableBackground = enableBackground,
                        onDisableBackground = disableBackground
                    )
                }
            }
        }
    }
}

@Composable
private fun CompanionHome(
    onStartShare: () -> Unit,
    onEnableBackground: () -> Unit,
    onDisableBackground: () -> Unit
) {
    val code = remember { Random.nextInt(100000, 999999).toString() }
    var approved by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Wonder Companion", style = MaterialTheme.typography.headlineMedium)
        Text("Your device stays in control. Only share your screen when you choose to.")
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Pairing code", style = MaterialTheme.typography.titleMedium)
                Text(code, style = MaterialTheme.typography.headlineLarge)
                Text("This demo code is local to this installation session. Network pairing is not configured yet.")
            }
        }
        Row {
            Checkbox(checked = approved, onCheckedChange = { approved = it })
            Text("I understand that screen contents will be visible to the person I pair with.")
        }
        Button(onClick = onStartShare, enabled = approved, modifier = Modifier.fillMaxWidth()) {
            Text("Start screen sharing")
        }
        Text("Android will show its own screen-capture approval dialog. You can cancel it at any time.")
        HorizontalDivider()
        Text("Background availability", style = MaterialTheme.typography.titleMedium)
        Text("Keep Companion running when you leave this screen or swipe the app away.")
        Button(onClick = onEnableBackground, modifier = Modifier.fillMaxWidth()) {
            Text("Enable background availability")
        }
        OutlinedButton(onClick = onDisableBackground, modifier = Modifier.fillMaxWidth()) {
            Text("Stop background service")
        }
    }
}

@Composable
private fun ControllerHome(
    onEnableBackground: () -> Unit,
    onDisableBackground: () -> Unit
) {
    var code by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Wonder Controller", style = MaterialTheme.typography.headlineMedium)
        Text("Pair with a Companion device using the code shown on that device.")
        OutlinedTextField(value = code, onValueChange = { code = it.filter(Char::isDigit).take(6) }, label = { Text("6-digit pairing code") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {}, enabled = code.length == 6, modifier = Modifier.fillMaxWidth()) { Text("Connect") }
        Text("Secure internet pairing and live viewing are not connected in this initial source commit.")
        HorizontalDivider()
        Text("Background availability", style = MaterialTheme.typography.titleMedium)
        Text("Keep Controller running when you leave this screen or swipe the app away.")
        Button(onClick = onEnableBackground, modifier = Modifier.fillMaxWidth()) {
            Text("Enable background availability")
        }
        OutlinedButton(onClick = onDisableBackground, modifier = Modifier.fillMaxWidth()) {
            Text("Stop background service")
        }
    }
}
