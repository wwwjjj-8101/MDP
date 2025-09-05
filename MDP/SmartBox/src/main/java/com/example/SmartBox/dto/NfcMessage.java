package com.example.SmartBox.dto;

// MQTT NFC 메시지(json) 파싱용: {"nfcTagId":"ABC123"}
public record NfcMessage(String nfcTagId) {}
