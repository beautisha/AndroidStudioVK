package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.net.toUri
import androidx.core.text.isDigitsOnly
import com.example.myapplication.ui.theme.MyApplicationTheme
const val message_tag = "message"
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MyApplicationScreen()
            }
        }
    }
}

@Composable
fun MyApplicationScreen() {
    var text by remember { mutableStateOf("") }
    val context = LocalContext.current
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
            }
        )
        Button(
            onClick = { openSecondActivity(context, text) },
            enabled = text.trim().isNotEmpty()
        ) {
            Text("Открыть вторую Activity")
        }
        Button(
            onClick = {callFriend(context, text)},
            enabled =
                if (text.trim().length != 11) false
                else if (text.trim().isDigitsOnly()) true
                else false
        ) {
            Text("Позвонить другу")
        }
        Button(
            onClick = {shareText(context, text)},
        ) {
            Text("Поделиться текстом")
        }
    }
}

private fun openSecondActivity(context: Context, message: String) {
    val intent = Intent(context, SideActivity::class.java).apply {
        putExtra(message_tag, message)
    }
    context.startActivity(intent)
}

private fun callFriend(context: Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data =  "tel:$phoneNumber".toUri()
    }
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    }
}

private fun shareText(context: Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    }
}

@Composable
fun Preview() {
    MyApplicationTheme {
        MyApplicationScreen()
    }
}