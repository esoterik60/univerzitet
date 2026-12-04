package com.univerzitet.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Predmet - obavezan predmet")
class PredmetTest {

    @Test
    @DisplayName("Predmet sa više od 7 ESPB je obavezan")
    void predmetSaViseOdSedamPoenaJeObavezan() {
        Predmet predmet = new Predmet("Algoritmi", 8, 2);

        assertTrue(predmet.isObavezan());
    }

    @Test
    @DisplayName("Predmet sa tačno 7 ESPB nije obavezan (granična vrednost)")
    void predmetSaTacnoSedamPoenaNijeObavezan() {
        Predmet predmet = new Predmet("Web programiranje", 7, 2);

        assertFalse(predmet.isObavezan());
    }

    @Test
    @DisplayName("Predmet sa manje od 7 ESPB nije obavezan")
    void predmetSaManjePoenaNijeObavezan() {
        Predmet predmet = new Predmet("Engleski", 2, 1);

        assertFalse(predmet.isObavezan());
    }
}
