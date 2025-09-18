package com.example.mqttclient.domain

import kotlinx.coroutines.flow.Flow

interface MqttRepository {
    suspend fun connect()
    suspend fun publish(topic: String, message: String)
    fun subscribe(topic: String): Flow<String>
}
