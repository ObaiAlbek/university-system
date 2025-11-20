package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    private Long matrNr;

    private String name;
    private LocalDate geburtsdatum;
    private int semester;
    private String email;
    private int credits;

    @ManyToOne
    @JoinColumn(name = "studiengang_id")
    private Studiengang studiengang;
}
