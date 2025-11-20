package com.university.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.university.model.Stundenplan;
import com.university.service.StundenplanService;

import java.util.List;

@RestController
@RequestMapping("/api/stundenplan")
@RequiredArgsConstructor
public class StundenplanController {

    private final StundenplanService service;

    @GetMapping
    public List<Stundenplan> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Stundenplan getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Stundenplan create(@RequestBody Stundenplan s) {
        return service.save(s);
    }

    @PutMapping("/{id}")
    public Stundenplan update(@PathVariable Long id, @RequestBody Stundenplan s) {
        s.setPlanId(id);
        return service.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
