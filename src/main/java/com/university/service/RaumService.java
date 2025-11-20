package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.RaumRepository;
import com.university.model.Raum;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RaumService {

    private final RaumRepository repo;

    public List<Raum> findAll() {
        return repo.findAll();
    }

    public Raum findById(String id) {
        return repo.findById(id).orElse(null);
    }

    public Raum save(Raum r) {
        return repo.save(r);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}
