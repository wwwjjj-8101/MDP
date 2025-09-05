package com.example.SmartBox.service;

import com.example.SmartBox.model.Item;
import com.example.SmartBox.model.WeightLog;
import com.example.SmartBox.repository.ItemRepository;
import com.example.SmartBox.repository.WeightLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service @RequiredArgsConstructor
public class WeightLogService {
    private final WeightLogRepository weightLogRepository;
    private final ItemRepository itemRepository;

    @Transactional
    public WeightLog append(Long itemId, double weight, LocalDateTime ts) {
        Item item = itemRepository.findById(itemId).orElseThrow();
        WeightLog wl = new WeightLog();
        wl.setItem(item);
        wl.setWeight(weight);
        wl.setTimestamp(ts);
        return weightLogRepository.save(wl);
    }
}
