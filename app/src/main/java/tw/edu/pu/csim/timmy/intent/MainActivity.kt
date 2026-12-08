package tw.edu.pu.csim.timmy.intent

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import tw.edu.pu.csim.timmy.intent.ui.theme.IntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CameraPermission(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraPermission(modifier: Modifier = Modifier) {
    // 宣告權限狀態
    val cameraPermissionState = rememberPermissionState(
        Manifest.permission.CAMERA
    )

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 根據狀態顯示不同 UI
        if (cameraPermissionState.status.isGranted) {
            // 已授權：純顯示文字或相機畫面，不需要按鈕
            Text("✅ 權限已允許，可以使用相機！")
        } else {
            // 未授權：顯示請求按鈕
            Button(
                onClick = {
                    cameraPermissionState.launchPermissionRequest()
                }
            ) {
                Text("請求相機權限")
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