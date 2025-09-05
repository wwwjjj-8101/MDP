package com.example.SmartBox.controller;

import com.example.SmartBox.dto.ReservationRequest;
import com.example.SmartBox.model.Reservation;
import com.example.SmartBox.repository.ReservationRepository;
import com.example.SmartBox.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;

    @PostMapping
    public Reservation create(@RequestBody ReservationRequest req) {
        return reservationService.create(req.itemId(), req.startTime(), req.endTime());
    }

    @GetMapping
    public List<Reservation> list() {
        return reservationRepository.findAll();
    }
}
