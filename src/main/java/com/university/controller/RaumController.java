package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Raum;
import com.university.service.RaumService;

import java.util.List;

@RestController
@RequestMapping("/api/raeume")
@RequiredArgsConstructor
public class RaumController {

    private final RaumService service;

    @GetMapping
    public List<Raum> getAll() {
        return service.findAll();
    }

    @GetMapping("/{nr}")
    public Raum getOne(@PathVariable String nr) {
        return service.findById(nr);
    }

    @PostMapping
    public Raum create(@RequestBody Raum r) {
        return service.save(r);
    }

    @PutMapping("/{nr}")
    public Raum update(@PathVariable String nr, @RequestBody Raum r) {
        r.setRaumNr(nr);
        return service.save(r);
    }

    @DeleteMapping("/{nr}")
    public void delete(@PathVariable String nr) {
        service.delete(nr);
    }
}
