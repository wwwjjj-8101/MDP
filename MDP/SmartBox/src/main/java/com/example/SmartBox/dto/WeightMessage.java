package com.example.SmartBox.dto;

// MQTT 로드셀 메시지(json) 파싱용: {"itemId":1,"weight":123.4,"timestamp":"2025-09-04T12:00:00"}
public record WeightMessage(Long itemId, double weight, String timestamp) {}
