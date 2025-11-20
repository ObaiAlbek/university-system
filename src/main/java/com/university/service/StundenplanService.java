package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.StundenplanRepository;
import com.university.model.Stundenplan;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StundenplanService {

    private final StundenplanRepository repo;

    public List<Stundenplan> findAll() {
        return repo.findAll();
    }

    public Stundenplan findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Stundenplan save(Stundenplan s) {
        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
