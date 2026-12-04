package com.univerzitet.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.greaterThan;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DisplayName("REST API - /api/predmeti")
class PredmetApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /api/predmeti vraća sve predmete")
    void vracaSvePredmete() throws Exception {
        mockMvc.perform(get("/api/predmeti"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(7)))
                .andExpect(jsonPath("$[0].naziv").exists());
    }

    @Test
    @DisplayName("GET /api/predmeti/{id} vraća predmet po ID-u")
    void vracaPredmetPoId() throws Exception {
        mockMvc.perform(get("/api/predmeti/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.naziv", is("Matematika 1")));
    }

    @Test
    @DisplayName("GET /api/predmeti/{id} vraća 404 za nepostojeći ID")
    void vraca404ZaNepostojeciId() throws Exception {
        mockMvc.perform(get("/api/predmeti/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/predmeti/obavezni vraća samo predmete sa više od 7 ESPB")
    void vracaObaveznePredmete() throws Exception {
        mockMvc.perform(get("/api/predmeti/obavezni"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[*].brojPoena", everyItem(greaterThan(7))));
    }

    @Test
    @DisplayName("GET /api/predmeti/godina/{godina} vraća predmete iz izabrane godine")
    void vracaPredmetePoGodini() throws Exception {
        mockMvc.perform(get("/api/predmeti/godina/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[*].godina", everyItem(is(1))));
    }

    @Test
    @DisplayName("GET /api/predmeti/search pronalazi predmete po delu naziva")
    void pretrazujePoNazivu() throws Exception {
        mockMvc.perform(get("/api/predmeti/search").param("naziv", "program"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].naziv", everyItem(containsString("rogram"))));
    }

    @Test
    @DisplayName("GET /api/predmeti/smer/{smerId} vraća predmete jednog smera")
    void vracaPredmetePoSmeru() throws Exception {
        mockMvc.perform(get("/api/predmeti/smer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(6)))
                .andExpect(jsonPath("$[*].smer.id", everyItem(is(1))));
    }

    @Test
    @DisplayName("POST /api/predmeti kreira novi predmet")
    void kreiraNoviPredmet() throws Exception {
        String noviPredmet = """
                {
                  "naziv": "Operativni sistemi",
                  "brojPoena": 8,
                  "godina": 3,
                  "smer": {"id": 1}
                }
                """;

        mockMvc.perform(post("/api/predmeti")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(noviPredmet))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.naziv", is("Operativni sistemi")))
                .andExpect(jsonPath("$.brojPoena", is(8)))
                .andExpect(jsonPath("$.godina", is(3)))
                .andExpect(jsonPath("$.smer.id", is(1)));
    }

    @Test
    @DisplayName("PUT /api/predmeti/{id} menja postojeći predmet")
    void menjaPostojeciPredmet() throws Exception {
        String izmene = """
                {
                  "naziv": "Matematika 2",
                  "brojPoena": 6,
                  "godina": 2,
                  "smer": {"id": 2}
                }
                """;

        mockMvc.perform(put("/api/predmeti/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(izmene))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv", is("Matematika 2")))
                .andExpect(jsonPath("$.brojPoena", is(6)))
                .andExpect(jsonPath("$.smer.id", is(2)));
    }

    @Test
    @DisplayName("PUT /api/predmeti/{id} vraća 404 za nepostojeći ID")
    void menjaNepostojeciPredmet() throws Exception {
        mockMvc.perform(put("/api/predmeti/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\": \"Test\", \"brojPoena\": 5, \"godina\": 1}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/predmeti/{id} briše predmet")
    void brisePredmet() throws Exception {
        mockMvc.perform(delete("/api/predmeti/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/predmeti/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/predmeti/{id} vraća 404 za nepostojeći ID")
    void briseNepostojeciPredmet() throws Exception {
        mockMvc.perform(delete("/api/predmeti/9999"))
                .andExpect(status().isNotFound());
    }
}
