package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.PruefungsergebnisRepository;
import com.university.model.Pruefungsergebnis;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PruefungsergebnisService {

    private final PruefungsergebnisRepository repo;

    public List<Pruefungsergebnis> findAll() {
        return repo.findAll();
    }

    public Pruefungsergebnis findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Pruefungsergebnis save(Pruefungsergebnis e) {
        return repo.save(e);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
