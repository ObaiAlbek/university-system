package com.university.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pruefungsergebnis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double note;

    @ManyToOne
    @JoinColumn(name = "matr_nr")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "pruefung_id")
    private Pruefung pruefung;
}
