package com.example.SmartBox.dto;

import java.time.LocalDateTime;

public record ReservationRequest(Long itemId, LocalDateTime startTime, LocalDateTime endTime) {}
