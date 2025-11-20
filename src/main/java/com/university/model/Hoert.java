package com.university.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hoert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double note;
    private int versuch;

    @ManyToOne
    @JoinColumn(name = "matr_nr")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "vorlesung_id")
    private Vorlesung vorlesung;
}
