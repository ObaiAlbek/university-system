package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Studiengang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studiengangId;

    private String name;
    private String abschluss; // B.Sc., M.Sc.

    @ManyToOne
    @JoinColumn(name = "fakultaet_id")
    private Fakultaet fakultaet;

    @OneToMany(mappedBy = "studiengang")
    private List<Student> studenten;
}
