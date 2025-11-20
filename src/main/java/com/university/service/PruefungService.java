package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.PruefungRepository;
import com.university.model.Pruefung;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PruefungService {

    private final PruefungRepository repo;

    public List<Pruefung> findAll() {
        return repo.findAll();
    }

    public Pruefung findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Pruefung save(Pruefung p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
