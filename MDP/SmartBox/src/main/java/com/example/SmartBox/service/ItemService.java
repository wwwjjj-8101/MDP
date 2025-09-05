package com.example.SmartBox.service;

import com.example.SmartBox.model.Item;
import com.example.SmartBox.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service @RequiredArgsConstructor
public class ItemService {
    private final ItemRepository itemRepository;

    @Transactional
    public Item register(String name, String nfcTagId) {
        Item item = itemRepository.findByNfcTagId(nfcTagId).orElseGet(Item::new);
        item.setName(name);
        item.setNfcTagId(nfcTagId);
        item.setStored(true); // 등록 시 보관 중으로 간주
        return itemRepository.save(item);
    }

    public Optional<Item> findByNfc(String nfcTagId) {
        return itemRepository.findByNfcTagId(nfcTagId);
    }

    @Transactional
    public Item setStored(Long itemId, boolean stored) {
        Item item = itemRepository.findById(itemId).orElseThrow();
        item.setStored(stored);
        return item;
    }

    @Transactional
    public void delete(Long id) {
        itemRepository.deleteById(id);
    }
}
