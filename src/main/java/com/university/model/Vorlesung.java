package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vorlesung {

    @Id
    private Long vorlNr;

    private String titel;
    private int ects;
    private int sws;
    private int semesterEmpfohlen;

    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;

    @OneToMany(mappedBy = "vorlesung")
    private List<Pruefung> pruefungen;

    @OneToMany(mappedBy = "vorlesung")
    private List<Stundenplan> stundenplaene;
}
