package com.university.repository;

import com.university.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryIT {

    @Autowired
    private StudentRepository repo;

    @Test
    void testSaveAndLoad() {
        Student s = new Student(1L, "Jonas", LocalDate.now(), 2, "j@mail.com", 20, null);
        repo.save(s);

        Student loaded = repo.findById(1L).orElse(null);
        assertNotNull(loaded);
        assertEquals("Jonas", loaded.getName());
    }

    @Test
    void testDelete() {
        Student s = new Student(2L, "Anna", LocalDate.now(), 3, "a@mail.com", 45, null);
        repo.save(s);

        repo.deleteById(2L);

        assertFalse(repo.findById(2L).isPresent());
    }
}
