package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Hoert;
import com.university.service.HoertService;

import java.util.List;

@RestController
@RequestMapping("/api/hoert")
@RequiredArgsConstructor
public class HoertController {

    private final HoertService service;

    @GetMapping
    public List<Hoert> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Hoert getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Hoert create(@RequestBody Hoert h) {
        return service.save(h);
    }

    @PutMapping("/{id}")
    public Hoert update(@PathVariable Long id, @RequestBody Hoert h) {
        h.setId(id);
        return service.save(h);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
