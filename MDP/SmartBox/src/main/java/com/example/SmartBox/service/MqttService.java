package com.example.SmartBox.service;

import lombok.RequiredArgsConstructor;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class MqttService {
    private final MqttClient mqttClient;

    public void publish(String topic, String payload, int qos) {
        try {
            MqttMessage msg = new MqttMessage(payload.getBytes());
            msg.setQos(qos);
            mqttClient.publish(topic, msg);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void subscribe(String topic, org.eclipse.paho.client.mqttv3.IMqttMessageListener listener) {
        try {
            mqttClient.subscribe(topic, listener);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
