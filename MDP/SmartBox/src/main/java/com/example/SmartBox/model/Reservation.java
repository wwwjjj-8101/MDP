package com.example.SmartBox.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "item_id")
    private Item item;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private boolean checked = false; // 스케줄러가 검사 완료했는지
    private boolean alarmTriggered = false; // 알람 발생 여부
}
