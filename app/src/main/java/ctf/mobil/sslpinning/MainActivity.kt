package ctf.mobil.sslpinning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import ctf.mobil.sslpinning.ui.theme.SSLPinningTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import okhttp3.Request

class MainActivity : ComponentActivity() {

    private val url = "https://50480301e2a4.ngrok-free.app/api/ssl-pinning?ssl_token=SSLp1nT0k3nXyZ"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SSLPinningTheme {
                var result by remember { mutableStateOf("🔐 SSL Pinning") }
                var hintVisible by remember { mutableStateOf(true) }

                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    Column(
                        modifier = Modifier
                            .padding(padding)
                            .padding(16.dp)
                    ) {
                        Text(text = result, style = MaterialTheme.typography.headlineSmall)
                        Spacer(modifier = Modifier.height(12.dp))
                        if (hintVisible) {
                            Text(
                                text = "💡 Hint: Frida bilan CertificatePinner bypass qil.\nBypass qilsang FLAG chiqadi!",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = {
                            hintVisible = false
                            lifecycleScope.launch(Dispatchers.IO) {
                                try {
                                    val flag = makePinnedRequest()
                                    result = "✅ Bypass muvaffaqiyatli!\nFLAG: $flag"
                                } catch (e: Exception) {
                                    result = "❌ Sertifikat tekshiruvi xatoligi (expected fail)\n${e.message}"
                                }
                            }
                        }) {
                            Text("Flagni so‘rash")
                        }
                    }
                }
            }
        }
    }

    private fun makePinnedRequest(): String {
        val fakeSha256Pin = "sha256/2324ewrflkksd45fdsfsdfsdfa="

        val certificatePinner = CertificatePinner.Builder()
            .add("50480301e2a4.ngrok-free.app", fakeSha256Pin)
            .build()

        val client = OkHttpClient.Builder()
            .certificatePinner(certificatePinner)
            .build()

        val request = Request.Builder()
            .url(url)
            .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw Exception("Kod: ${response.code}")
            return response.body?.string()?.trim() ?: "Bo‘sh javob"
        }
    }
}
