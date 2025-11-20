package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.FakultaetRepository;
import com.university.model.Fakultaet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FakultaetService {

    private final FakultaetRepository repo;

    public List<Fakultaet> findAll() {
        return repo.findAll();
    }

    public Fakultaet findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Fakultaet save(Fakultaet f) {
        return repo.save(f);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
