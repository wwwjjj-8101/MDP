package com.example.SmartBox.controller;

import com.example.SmartBox.model.Box;
import com.example.SmartBox.service.BoxService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boxes")
public class BoxController {

    private final BoxService service;

    public BoxController(BoxService service) {
        this.service = service;
    }

    @GetMapping
    public List<Box> getAllBoxes() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Box getBox(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Box createBox(@RequestBody Box box) {
        return service.save(box);
    }

    @PutMapping("/{id}")
    public Box updateBox(@PathVariable Long id, @RequestBody Box box) {
        box.setId(id);
        return service.save(box);
    }

    @DeleteMapping("/{id}")
    public void deleteBox(@PathVariable Long id) {
        service.delete(id);
    }
}
