package com.university.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Professor {

    @Id
    private Long persNr;

    private String name;
    private String rang;     // Dr., Prof.
    private String fachgebiet;
    private String buero;
    private String email;

    @OneToMany(mappedBy = "professor")
    private List<Vorlesung> vorlesungen;
}
