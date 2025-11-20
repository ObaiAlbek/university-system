package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Pruefungsergebnis;
import com.university.service.PruefungsergebnisService;

import java.util.List;

@RestController
@RequestMapping("/api/ergebnisse")
@RequiredArgsConstructor
public class PruefungsergebnisController {

    private final PruefungsergebnisService service;

    @GetMapping
    public List<Pruefungsergebnis> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Pruefungsergebnis getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Pruefungsergebnis create(@RequestBody Pruefungsergebnis e) {
        return service.save(e);
    }

    @PutMapping("/{id}")
    public Pruefungsergebnis update(@PathVariable Long id, @RequestBody Pruefungsergebnis e) {
        e.setId(id);
        return service.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
