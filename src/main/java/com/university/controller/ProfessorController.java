package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Professor;
import com.university.service.ProfessorService;

import java.util.List;

@RestController
@RequestMapping("/api/professoren")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService service;

    @GetMapping
    public List<Professor> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Professor getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Professor create(@RequestBody Professor p) {
        return service.save(p);
    }

    @PutMapping("/{id}")
    public Professor update(@PathVariable Long id, @RequestBody Professor p) {
        p.setPersNr(id);
        return service.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
