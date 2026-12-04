package com.univerzitet.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Student - izračunavanje proseka")
class StudentTest {

    @Test
    @DisplayName("Prosek je aritmetička sredina ocena")
    void prosekRacunaAritmetickuSredinu() {
        Student student = new Student("Marko Marković", Arrays.asList(9.0, 8.0, 10.0), 19);

        assertEquals(9.0, student.prosek(), 0.0001);
    }

    @Test
    @DisplayName("Prosek je 0 kada student nema nijednu ocenu")
    void prosekJeNulaBezOcena() {
        Student student = new Student("Novi Student", List.of(), 20);

        assertEquals(0.0, student.prosek(), 0.0001);
    }

    @Test
    @DisplayName("Prosek je 0 kada je lista ocena null")
    void prosekJeNulaKadaJeListaOcenaNull() {
        Student student = new Student();
        student.setOcene(null);

        assertEquals(0.0, student.prosek(), 0.0001);
    }

    @Test
    @DisplayName("Prosek se računa i sa jednom ocenom")
    void prosekSaJednomOcenom() {
        Student student = new Student("Ana Anić", List.of(9.5), 21);

        assertEquals(9.5, student.prosek(), 0.0001);
    }
}
