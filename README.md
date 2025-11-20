```mermaid
classDiagram

    %% ============================
    %% ENTITIES (KLASSEN)
    %% ============================

    class Student {
        +Long matrNr
        +String name
        +LocalDate geburtsdatum
        +int semester
        +String email
        +int credits
    }

    class Studiengang {
        +Long studiengangId
        +String name
        +String abschluss
    }

    class Fakultaet {
        +Long fakultaetId
        +String name
        +String buero
    }

    class Professor {
        +Long persNr
        +String name
        +String rang
        +String fachgebiet
        +String buero
        +String email
    }

    class Vorlesung {
        +Long vorlNr
        +String titel
        +int ects
        +int sws
        +int semesterEmpfohlen
    }

    class Pruefung {
        +Long pruefungsId
        +Date datum
        +String raum
        +String typ
    }

    class Pruefungsergebnis {
        +Long id
        +double note
    }

    class Hoert {
        +Long id
        +int versuch
        +double note
    }

    class Raum {
        +String raumNr
        +String gebaeude
        +int kapazitaet
        +String ausstattung
    }

    class Stundenplan {
        +Long planId
        +String tag
        +String uhrzeit
    }

    %% ============================
    %% RELATIONSHIPS
    %% ============================

    Student --> Studiengang : gehoert_zu
    Studiengang --> Fakultaet : gehoert_zu

    Fakultaet --> Professor : dekan

    Professor --> Vorlesung : haelt

    Student --> Hoert : hoert
    Vorlesung --> Hoert : wird_gehoert

    Vorlesung --> Pruefung : pruefungen
    Pruefung --> Pruefungsergebnis : ergebnisse

    Vorlesung --> Stundenplan : eintrag
    Raum --> Stundenplan : findet_statt
