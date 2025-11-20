package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Pruefung;

public interface PruefungRepository extends JpaRepository<Pruefung, Long> {
}
