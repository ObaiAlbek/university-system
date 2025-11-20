package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Pruefungsergebnis;

public interface PruefungsergebnisRepository extends JpaRepository<Pruefungsergebnis, Long> {
}
