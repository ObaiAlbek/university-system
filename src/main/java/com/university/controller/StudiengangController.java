package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Studiengang;
import com.university.service.StudiengangService;

import java.util.List;

@RestController
@RequestMapping("/api/studiengaenge")
@RequiredArgsConstructor
public class StudiengangController {

    private final StudiengangService service;

    @GetMapping
    public List<Studiengang> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Studiengang getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Studiengang create(@RequestBody Studiengang s) {
        return service.save(s);
    }

    @PutMapping("/{id}")
    public Studiengang update(@PathVariable Long id, @RequestBody Studiengang s) {
        s.setStudiengangId(id);
        return service.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
