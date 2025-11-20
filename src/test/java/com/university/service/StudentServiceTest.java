package com.university.service;

import com.university.model.Student;
import com.university.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repo;

    @InjectMocks
    private StudentService service;

    @Test
    void testFindAll() {
        when(repo.findAll()).thenReturn(
                List.of(new Student(1L, "Max", LocalDate.now(), 1, "max@mail.com", 30, null))
        );

        List<Student> result = service.findAll();

        assertEquals(1, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Student s = new Student(1L, "Max", LocalDate.now(), 1, "m@mail.com", 30, null);
        when(repo.findById(1L)).thenReturn(Optional.of(s));

        Student result = service.findById(1L);

        assertNotNull(result);
        assertEquals("Max", result.getName());
        verify(repo).findById(1L);
    }

    @Test
    void testSave() {
        Student s = new Student(1L, "Max", LocalDate.now(), 1, "m@mail.com", 30, null);
        when(repo.save(s)).thenReturn(s);

        Student result = service.save(s);

        assertEquals("Max", result.getName());
        verify(repo).save(s);
    }

    @Test
    void testDelete() {
        service.delete(1L);
        verify(repo).deleteById(1L);
    }
}
