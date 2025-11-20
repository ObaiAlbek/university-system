package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Fakultaet;

public interface FakultaetRepository extends JpaRepository<Fakultaet, Long> {
}
