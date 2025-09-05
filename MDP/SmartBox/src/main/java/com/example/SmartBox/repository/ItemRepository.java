package com.example.SmartBox.repository;

import com.example.SmartBox.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findByNfcTagId(String nfcTagId);
}
