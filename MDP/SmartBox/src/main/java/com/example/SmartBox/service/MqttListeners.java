package com.example.SmartBox.service;

import com.example.SmartBox.dto.NfcMessage;
import com.example.SmartBox.dto.WeightMessage;
import com.example.SmartBox.model.Item;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component @RequiredArgsConstructor
public class MqttListeners {

    private final MqttService mqtt;
    private final ItemService itemService;
    private final WeightLogService weightLogService;
    private final ObjectMapper om = new ObjectMapper();

    // 구독 토픽 정의
    private static final String TOPIC_NFC = "smartbox/nfc/scan";         // {"nfcTagId":"..."}
    private static final String TOPIC_WEIGHT = "smartbox/loadcell/data";  // {"itemId":1,"weight":123.4,"timestamp":"2025-09-04T12:00:00"}

    @PostConstruct
    public void init() {
        mqtt.subscribe(TOPIC_NFC, (t, msg) -> {
            try {
                NfcMessage m = om.readValue(msg.getPayload(), NfcMessage.class);
                // NFC로 들어오면 해당 태그의 Item 존재 확인만 (이름은 프론트에서 입력받아 등록)
                itemService.findByNfc(m.nfcTagId()).orElseGet(() ->
                        itemService.register("UNKNOWN", m.nfcTagId())
                );
                // 필요시 프론트로 WebSocket push 또는 MQTT publish로 "스캔됨" 알림
                System.out.println("NFC SCAN: " + m.nfcTagId());
            } catch (Exception e) { e.printStackTrace(); }
        });

        mqtt.subscribe(TOPIC_WEIGHT, (t, msg) -> {
            try {
                WeightMessage m = om.readValue(msg.getPayload(), WeightMessage.class);
                weightLogService.append(
                        m.itemId(),
                        m.weight(),
                        LocalDateTime.parse(m.timestamp())
                );
                System.out.println("WEIGHT LOG: item=" + m.itemId() + " w=" + m.weight());
            } catch (Exception e) { e.printStackTrace(); }
        });
    }
}
