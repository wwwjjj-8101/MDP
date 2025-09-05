package com.example.SmartBox.controller;

import com.example.SmartBox.dto.ItemCreateRequest;
import com.example.SmartBox.dto.ItemDto;
import com.example.SmartBox.model.Item;
import com.example.SmartBox.repository.ItemRepository;
import com.example.SmartBox.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;
    private final ItemRepository itemRepository;

    @PostMapping
    public ItemDto create(@RequestBody ItemCreateRequest req) {
        Item saved = itemService.register(req.name(), req.nfcTagId());
        return new ItemDto(saved.getId(), saved.getName(), saved.getNfcTagId(), saved.isStored());
    }

    @GetMapping
    public List<Item> list() { return itemRepository.findAll(); }

    @PatchMapping("/{id}/stored")
    public ItemDto setStored(@PathVariable Long id, @RequestParam boolean stored) {
        Item updated = itemService.setStored(id, stored);
        return new ItemDto(updated.getId(), updated.getName(), updated.getNfcTagId(), updated.isStored());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { itemService.delete(id); }
}
