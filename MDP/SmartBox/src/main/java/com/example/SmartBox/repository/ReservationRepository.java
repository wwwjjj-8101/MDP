package com.example.SmartBox.repository;

import com.example.SmartBox.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByEndTimeBeforeAndCheckedFalse(LocalDateTime now);
}
