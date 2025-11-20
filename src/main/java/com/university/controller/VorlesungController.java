package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Vorlesung;
import com.university.service.VorlesungService;

import java.util.List;

@RestController
@RequestMapping("/api/vorlesungen")
@RequiredArgsConstructor
public class VorlesungController {

    private final VorlesungService service;

    @GetMapping
    public List<Vorlesung> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Vorlesung getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Vorlesung create(@RequestBody Vorlesung v) {
        return service.save(v);
    }

    @PutMapping("/{id}")
    public Vorlesung update(@PathVariable Long id, @RequestBody Vorlesung v) {
        v.setVorlNr(id);
        return service.save(v);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
