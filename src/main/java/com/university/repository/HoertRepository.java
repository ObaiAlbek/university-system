package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Hoert;

public interface HoertRepository extends JpaRepository<Hoert, Long> {
}
