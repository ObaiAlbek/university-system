package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pruefung {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pruefungsId;

    private LocalDate datum;
    private String raum;
    private String typ; // Klausur / Projekt / Präsentation

    @ManyToOne
    @JoinColumn(name = "vorlesung_id")
    private Vorlesung vorlesung;

    @OneToMany(mappedBy = "pruefung")
    private List<Pruefungsergebnis> ergebnisse;
}
