package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Raum;

public interface RaumRepository extends JpaRepository<Raum, String> {
}
