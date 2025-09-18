package com.example.mqttclient.data

import com.example.mqttclient.domain.MqttRepository
import com.hivemq.client.mqtt.MqttClient
import com.hivemq.client.mqtt.datatypes.MqttQos
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.util.*

class MqttRepositoryImpl(
//    private val serverUri: String = "broker.hivemq.com",
    private val serverUri: String = "192.168.45.107",
    private val port: Int = 1883
) : MqttRepository {

    private val client = MqttClient.builder()
        .identifier(UUID.randomUUID().toString())
        .serverHost(serverUri)
        .serverPort(port)
        .useMqttVersion3()
        .buildAsync()

    override suspend fun connect() {
        try {
            client.connect().get()
        } catch (e: Exception) {
            throw Exception("MQTT connection failed: ${e.message}", e)
        }
    }

    override suspend fun publish(topic: String, message: String) {
        try {
            client.publishWith()
                .topic(topic)
                .qos(MqttQos.AT_LEAST_ONCE)
                .payload(message.toByteArray())
                .send()
                .get()
        } catch (e: Exception) {
            throw Exception("MQTT publish failed: ${e.message}", e)
        }
    }

    override fun subscribe(topic: String): Flow<String> = callbackFlow {
        val sub = client.subscribeWith()
            .topicFilter(topic)
            .qos(MqttQos.AT_LEAST_ONCE)
            .callback { publish ->
                trySend(publish.payloadAsBytes.decodeToString())
            }
            .send()

        awaitClose {
            client.unsubscribeWith().topicFilter(topic).send()
        }
    }
}
