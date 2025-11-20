package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.HoertRepository;
import com.university.model.Hoert;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HoertService {

    private final HoertRepository repo;

    public List<Hoert> findAll() {
        return repo.findAll();
    }

    public Hoert findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Hoert save(Hoert h) {
        return repo.save(h);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
