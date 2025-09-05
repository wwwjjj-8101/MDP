package com.example.SmartBox.service;

import com.example.SmartBox.model.Item;
import com.example.SmartBox.model.Reservation;
import com.example.SmartBox.repository.ItemRepository;
import com.example.SmartBox.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ItemRepository itemRepository;

    @Transactional
    public Reservation create(Long itemId, java.time.LocalDateTime start, java.time.LocalDateTime end) {
        Item item = itemRepository.findById(itemId).orElseThrow();
        Reservation r = new Reservation();
        r.setItem(item);
        r.setStartTime(start);
        r.setEndTime(end);
        r.setChecked(false);
        r.setAlarmTriggered(false);
        return reservationRepository.save(r);
    }
}
