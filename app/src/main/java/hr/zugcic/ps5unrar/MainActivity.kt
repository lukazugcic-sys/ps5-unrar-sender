package hr.zugcic.ps5unrar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.Socket
import java.io.FileInputStream
import android.content.Context

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                UnrarSenderScreen()
            }
        }
    }
}

@Composable
fun UnrarSenderScreen() {
    var ip by remember { mutableStateOf("192.168.1.100") }
    var status by remember { mutableStateOf("Ready") }
    var progress by remember { mutableStateOf(0f) }
    val scope = rememberCoroutineScope()
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = ip,
            onValueChange = { ip = it },
            label = { Text("PS5 IP") }
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            scope.launch {
                status = "Sending..."
                progress = 0f
                try {
                    sendPayload(context, ip) { p ->
                        progress = p
                    }
                    status = "Payload sent successfully! UnRAR running on PS5."
                    progress = 1f
                } catch (e: Exception) {
                    status = "Error: ${e.message}"
                }
            }
        }) {
            Text("Send unrar_ps5.elf")
        }
        Spacer(Modifier.height(16.dp))
        LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Text(status)
    }
}

suspend fun sendPayload(context: Context, host: String, onProgress: (Float) -> Unit) = withContext(Dispatchers.IO) {
    val asset = context.assets.open("unrar_ps5.elf")
    val bytes = asset.readBytes()
    asset.close()

    Socket(host, 9021).use { socket ->
        val out = socket.getOutputStream()
        val total = bytes.size
        var sent = 0
        val bufferSize = 8192
        var offset = 0
        while (offset < total) {
            val toSend = minOf(bufferSize, total - offset)
            out.write(bytes, offset, toSend)
            offset += toSend
            sent += toSend
            withContext(Dispatchers.Main) {
                onProgress(sent.toFloat() / total)
            }
        }
        out.flush()
    }
}
