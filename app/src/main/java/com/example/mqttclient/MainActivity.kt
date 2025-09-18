package com.example.mqttclient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mqttclient.data.MqttRepositoryImpl
import com.example.mqttclient.presentation.MqttViewModel
import com.example.mqttclient.ui.MainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = MqttRepositoryImpl()
        val viewModel = MqttViewModel(repository)

        viewModel.connectAndSubscribe("test/mytopic")

        setContent {
            MainScreen(viewModel)
        }
    }
}
