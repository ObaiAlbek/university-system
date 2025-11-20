package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Vorlesung;

public interface VorlesungRepository extends JpaRepository<Vorlesung, Long> {
}
