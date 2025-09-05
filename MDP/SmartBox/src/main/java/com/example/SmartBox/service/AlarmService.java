package com.example.SmartBox.service;

import com.example.SmartBox.model.Item;
import org.springframework.stereotype.Service;

@Service
public class AlarmService {
    // TODO: WebSocket, FCM, MQTT 등으로 알림 발송 구현
    public void trigger(Item item, String message) {
        System.out.println("🔔 ALARM :: item=" + item.getId() + " name=" + item.getName() + " msg=" + message);
    }
}
