package com.example.SmartBox.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Box {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    @Column(name = "is_stored")
    private boolean isStored;

    private LocalDateTime reservedTime;

    private boolean alarmOn;

}
