package com.example.SmartBox.service;

import com.example.SmartBox.model.Box;
import com.example.SmartBox.repository.BoxRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoxService {

    private final BoxRepository repository;

    public BoxService(BoxRepository repository) {
        this.repository = repository;
    }

    public List<Box> findAll() {
        return repository.findAll();
    }

    public Box findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Box not found"));
    }

    public Box save(Box box) {
        return repository.save(box);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
