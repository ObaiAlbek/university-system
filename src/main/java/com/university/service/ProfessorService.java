package com.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.university.repository.ProfessorRepository;
import com.university.model.Professor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository repo;

    public List<Professor> findAll() {
        return repo.findAll();
    }

    public Professor findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Professor save(Professor p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
