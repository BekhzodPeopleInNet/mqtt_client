package com.example.mqttclient.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mqttclient.domain.MqttRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MqttViewModel(private val repository: MqttRepository) : ViewModel() {

    private val _receivedMessages = MutableStateFlow("")
    val receivedMessages: StateFlow<String> = _receivedMessages

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun connectAndSubscribe(topic: String) {
        viewModelScope.launch {
            try {
                repository.connect()
                repository.subscribe(topic).collect { msg ->
                    _receivedMessages.value = msg
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message
            }
        }
    }

    fun publish(topic: String, message: String) {
        viewModelScope.launch {
            try {
                repository.publish(topic, message)
            } catch (e: Exception) {
                _errorMessage.value = e.message
            }
        }
    }
}
