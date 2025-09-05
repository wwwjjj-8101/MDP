package com.example.SmartBox.controller;

import com.example.SmartBox.model.WeightLog;
import com.example.SmartBox.repository.WeightLogRepository;
import com.example.SmartBox.service.WeightLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

// 필요 시 REST로도 무게 기록을 넣거나 조회
@RestController
@RequestMapping("/api/weights")
@RequiredArgsConstructor
public class WeightController {
    private final WeightLogService weightLogService;
    private final WeightLogRepository weightLogRepository;

    @PostMapping
    public WeightLog append(@RequestParam Long itemId, @RequestParam double weight) {
        return weightLogService.append(itemId, weight, LocalDateTime.now());
    }

    @GetMapping
    public List<WeightLog> list() {
        return weightLogRepository.findAll();
    }
}
