package tw.edu.pu.csim.timmy.intent

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import tw.edu.pu.csim.timmy.intent.ui.theme.IntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // 取得 Compose 目前的 Context
    val context = LocalContext.current

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "這是第一個 Activity 畫面！")
        Button(
            onClick = {
                // 建立顯式 Intent，明確指定目標為 DetailActivity
                val intent = Intent(context, DetailActivity::class.java)

                // 啟動 Activity
                context.startActivity(intent)
            }
        ) {
            Text("開啟 DetailActivity")
        }

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                // 建立隱式 Intent，開啟靜宜大學首頁
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.pu.edu.tw"))
                context.startActivity(intent)
            }
        ) {
            Text("開啟 靜宜大學 首頁")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val intent = Intent().apply {
                    action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
                    data = Uri.fromParts(
                        "package",
                        context.packageName,
                        null
                    )
                }
                context.startActivity(intent)
            }
        ) {
            Text("開啟本 App 設定頁")
        }
    }
}
