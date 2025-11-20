package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Studiengang;

public interface StudiengangRepository extends JpaRepository<Studiengang, Long> {
}
