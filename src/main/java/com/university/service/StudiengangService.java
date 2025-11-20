package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.StudiengangRepository;
import com.university.model.Studiengang;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudiengangService {

    private final StudiengangRepository repo;

    public List<Studiengang> findAll() {
        return repo.findAll();
    }

    public Studiengang findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Studiengang save(Studiengang g) {
        return repo.save(g);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
