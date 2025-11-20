package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Fakultaet;
import com.university.service.FakultaetService;

import java.util.List;

@RestController
@RequestMapping("/api/fakultaeten")
@RequiredArgsConstructor
public class FakultaetController {

    private final FakultaetService service;

    @GetMapping
    public List<Fakultaet> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Fakultaet getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Fakultaet create(@RequestBody Fakultaet f) {
        return service.save(f);
    }

    @PutMapping("/{id}")
    public Fakultaet update(@PathVariable Long id, @RequestBody Fakultaet f) {
        f.setFakultaetId(id);
        return service.save(f);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
