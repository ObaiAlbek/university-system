package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fakultaet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fakultaetId;

    private String name;
    private String buero;

    @OneToOne
    @JoinColumn(name = "dekan_id")
    private Professor dekan;

    @OneToMany(mappedBy = "fakultaet")
    private List<Studiengang> studiengaenge;
}
