package com.university.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stundenplan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long planId;

    private String tag; 
    private String uhrzeit;

    @ManyToOne
    @JoinColumn(name = "vorlesung_id")
    private Vorlesung vorlesung;

    @ManyToOne
    @JoinColumn(name = "raum_nr")
    private Raum raum;
}
