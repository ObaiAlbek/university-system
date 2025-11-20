package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.VorlesungRepository;
import com.university.model.Vorlesung;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VorlesungService {

    private final VorlesungRepository repo;

    public List<Vorlesung> findAll() {
        return repo.findAll();
    }

    public Vorlesung findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Vorlesung save(Vorlesung v) {
        return repo.save(v);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
