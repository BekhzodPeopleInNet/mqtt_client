package com.example.mqttclient.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mqttclient.presentation.MqttViewModel

@Composable
fun MainScreen(viewModel: MqttViewModel) {
    val context = LocalContext.current
    val received by viewModel.receivedMessages.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    // Show toast when error occurs
    LaunchedEffect(error) {
        error?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
        }
    }

    var message by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Received: $received")
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Message to send") }
        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            viewModel.publish("test/mytopic", message)
        }) {
            Text("Publish")
        }
    }
}
