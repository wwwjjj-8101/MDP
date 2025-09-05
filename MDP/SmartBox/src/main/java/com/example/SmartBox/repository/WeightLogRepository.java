package com.example.SmartBox.repository;

import com.example.SmartBox.model.WeightLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface WeightLogRepository extends JpaRepository<WeightLog, Long> {
    WeightLog findFirstByItemIdAndTimestampAfterOrderByTimestampAsc(Long itemId, LocalDateTime ts);
    WeightLog findFirstByItemIdAndTimestampBeforeOrderByTimestampDesc(Long itemId, LocalDateTime ts);
}
