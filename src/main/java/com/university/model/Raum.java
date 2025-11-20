package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Raum {

    @Id
    private String raumNr;

    private String gebaeude;
    private int kapazitaet;
    private String ausstattung;

    @OneToMany(mappedBy = "raum")
    private List<Stundenplan> plaene;
}
