-- ==========================
-- DATABASE SETUP
-- ==========================

CREATE DATABASE IF NOT EXISTS university;
USE university;

-- ==========================
-- ENUMS (als Check Constraints)
-- ==========================

-- Abschluss ENUM
-- (MySQL hat ENUM, aber CHECK ist sauberer & portabler)
ALTER TABLE IF EXISTS Studiengang DROP CHECK IF EXISTS chk_abschluss;

-- ==========================
-- TABLE: STUDIENGANG
-- ==========================

CREATE TABLE Studiengang (
    studiengang_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    abschluss ENUM('B.Sc.', 'M.Sc.') NOT NULL,
    fakultaet_id BIGINT
);

-- ==========================
-- TABLE: FAKULTÄT
-- ==========================

CREATE TABLE Fakultaet (
    fakultaet_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    buero VARCHAR(255),
    dekan_id BIGINT  -- FK → Professor.persNr
);

-- ==========================
-- TABLE: PROFESSOR
-- ==========================

CREATE TABLE Professor (
    pers_nr BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    rang VARCHAR(100),
    fachgebiet VARCHAR(255),
    buero VARCHAR(255),
    email VARCHAR(255)
);

-- FK: Dekan → Professor
ALTER TABLE Fakultaet
ADD CONSTRAINT fk_fakultaet_dekan
FOREIGN KEY (dekan_id) REFERENCES Professor(pers_nr)
ON DELETE SET NULL;

-- ==========================
-- FK: Studiengang → Fakultät
-- ==========================

ALTER TABLE Studiengang
ADD CONSTRAINT fk_studiengang_fakultaet
FOREIGN KEY (fakultaet_id) REFERENCES Fakultaet(fakultaet_id)
ON DELETE SET NULL;

-- ==========================
-- TABLE: STUDENT
-- ==========================

CREATE TABLE Student (
    matr_nr BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    geburtsdatum DATE,
    semester INT,
    email VARCHAR(255),
    credits INT DEFAULT 0,
    studiengang_id BIGINT,
    CONSTRAINT fk_student_studiengang
        FOREIGN KEY (studiengang_id) REFERENCES Studiengang(studiengang_id)
        ON DELETE SET NULL
);

-- ==========================
-- TABLE: VORLESUNG
-- ==========================

CREATE TABLE Vorlesung (
    vorl_nr BIGINT PRIMARY KEY AUTO_INCREMENT,
    titel VARCHAR(255) NOT NULL,
    ects INT,
    sws INT,
    semester_empfohlen INT,
    pers_nr BIGINT, -- Professor
    CONSTRAINT fk_vorlesung_professor
        FOREIGN KEY (pers_nr) REFERENCES Professor(pers_nr)
        ON DELETE SET NULL
);

-- ==========================
-- TABLE: HÖRT (m:n Student – Vorlesung)
-- ==========================

CREATE TABLE Hoert (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    matr_nr BIGINT,
    vorl_nr BIGINT,
    versuch INT DEFAULT 1,
    note DECIMAL(3,1),
    CONSTRAINT fk_hoert_student FOREIGN KEY (matr_nr) REFERENCES Student(matr_nr)
        ON DELETE CASCADE,
    CONSTRAINT fk_hoert_vorlesung FOREIGN KEY (vorl_nr) REFERENCES Vorlesung(vorl_nr)
        ON DELETE CASCADE
);

-- ==========================
-- TABLE: PRÜFUNG
-- ==========================

CREATE TABLE Pruefung (
    pruefungs_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    vorl_nr BIGINT,
    datum DATE,
    raum VARCHAR(100),
    typ ENUM('Klausur', 'Projekt', 'Praesentation'),
    CONSTRAINT fk_pruefung_vorlesung
        FOREIGN KEY (vorl_nr) REFERENCES Vorlesung(vorl_nr)
        ON DELETE CASCADE
);

-- ==========================
-- TABLE: PRÜFUNGSERGEBNIS (Student – Prüfung m:n)
-- ==========================

CREATE TABLE Pruefungsergebnis (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    matr_nr BIGINT,
    pruefungs_id BIGINT,
    note DECIMAL(3,1),
    CONSTRAINT fk_ergebnis_student FOREIGN KEY (matr_nr) REFERENCES Student(matr_nr)
        ON DELETE CASCADE,
    CONSTRAINT fk_ergebnis_pruefung FOREIGN KEY (pruefungs_id) REFERENCES Pruefung(pruefungs_id)
        ON DELETE CASCADE
);

-- ==========================
-- TABLE: RAUM
-- ==========================

CREATE TABLE Raum (
    raum_nr VARCHAR(20) PRIMARY KEY,
    gebaeude VARCHAR(50),
    kapazitaet INT,
    ausstattung VARCHAR(255)
);

-- ==========================
-- TABLE: STUNDENPLAN
-- ==========================

CREATE TABLE Stundenplan (
    plan_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    vorl_nr BIGINT,
    raum_nr VARCHAR(20),
    tag ENUM('Montag','Dienstag','Mittwoch','Donnerstag','Freitag'),
    uhrzeit VARCHAR(20),
    CONSTRAINT fk_stundenplan_vorlesung FOREIGN KEY (vorl_nr) REFERENCES Vorlesung(vorl_nr),
    CONSTRAINT fk_stundenplan_raum FOREIGN KEY (raum_nr) REFERENCES Raum(raum_nr)
);
