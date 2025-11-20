package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Pruefung;
import com.university.service.PruefungService;

import java.util.List;

@RestController
@RequestMapping("/api/pruefungen")
@RequiredArgsConstructor
public class PruefungController {

    private final PruefungService service;

    @GetMapping
    public List<Pruefung> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Pruefung getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Pruefung create(@RequestBody Pruefung p) {
        return service.save(p);
    }

    @PutMapping("/{id}")
    public Pruefung update(@PathVariable Long id, @RequestBody Pruefung p) {
        p.setPruefungsId(id);
        return service.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
