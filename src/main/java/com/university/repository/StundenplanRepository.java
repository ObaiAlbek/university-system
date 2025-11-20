package com.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.model.Stundenplan;

public interface StundenplanRepository extends JpaRepository<Stundenplan, Long> {
}
