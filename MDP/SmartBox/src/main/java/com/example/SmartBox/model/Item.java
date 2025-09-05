package com.example.SmartBox.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // 사용자 입력 물건명
    private String nfcTagId;    // NFC UID

    @Column(name = "is_stored") // 예약어 충돌 방지
    private boolean isStored;   // 현재 보관 여부
}
