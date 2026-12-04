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
import static org.hamcrest.Matchers.oneOf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DisplayName("REST API - /api/studenti")
class StudentApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /api/studenti vraća sve studente")
    void vracaSveStudente() throws Exception {
        mockMvc.perform(get("/api/studenti"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(6)))
                .andExpect(jsonPath("$[0].ime").exists());
    }

    @Test
    @DisplayName("GET /api/studenti/{id} vraća studenta po ID-u")
    void vracaStudentaPoId() throws Exception {
        mockMvc.perform(get("/api/studenti/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.ime", is("Marko Marković")));
    }

    @Test
    @DisplayName("GET /api/studenti/{id} vraća 404 za nepostojeći ID")
    void vraca404ZaNepostojeciId() throws Exception {
        mockMvc.perform(get("/api/studenti/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/studenti kreira novog studenta")
    void kreiraNovogStudenta() throws Exception {
        String noviStudent = """
                {
                  "ime": "Milan Milanović",
                  "brojGodina": 20,
                  "ocene": [9.0, 8.5, 10.0],
                  "smer": {"id": 1}
                }
                """;

        mockMvc.perform(post("/api/studenti")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(noviStudent))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.ime", is("Milan Milanović")))
                .andExpect(jsonPath("$.brojGodina", is(20)))
                .andExpect(jsonPath("$.ocene", hasSize(3)))
                .andExpect(jsonPath("$.smer.id", is(1)));
    }

    @Test
    @DisplayName("PUT /api/studenti/{id} menja postojećeg studenta")
    void menjaPostojecegStudenta() throws Exception {
        String izmene = """
                {
                  "ime": "Marko Marković Novi",
                  "brojGodina": 22,
                  "ocene": [10.0],
                  "smer": {"id": 2}
                }
                """;

        mockMvc.perform(put("/api/studenti/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(izmene))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ime", is("Marko Marković Novi")))
                .andExpect(jsonPath("$.brojGodina", is(22)))
                .andExpect(jsonPath("$.smer.id", is(2)));
    }

    @Test
    @DisplayName("PUT /api/studenti/{id} vraća 404 za nepostojeći ID")
    void menjaNepostojecegStudenta() throws Exception {
        mockMvc.perform(put("/api/studenti/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ime\": \"Test\", \"brojGodina\": 20}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/studenti/{id} briše studenta")
    void briseStudenta() throws Exception {
        mockMvc.perform(delete("/api/studenti/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/studenti/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/studenti/{id} vraća 404 za nepostojeći ID")
    void briseNepostojecegStudenta() throws Exception {
        mockMvc.perform(delete("/api/studenti/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/studenti/brucosi vraća studente sa 19 godina")
    void vracaBrucose() throws Exception {
        mockMvc.perform(get("/api/studenti/brucosi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[*].brojGodina", everyItem(is(19))));
    }

    @Test
    @DisplayName("GET /api/studenti/najbolji vraća studenta sa najvećim prosekom")
    void vracaNajboljegStudenta() throws Exception {
        mockMvc.perform(get("/api/studenti/najbolji"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ime", oneOf("Jovana Jovanović", "Milica Milić")));
    }

    @Test
    @DisplayName("GET /api/studenti/search pronalazi studenta po imenu")
    void pretrazujePoImenu() throws Exception {
        mockMvc.perform(get("/api/studenti/search").param("ime", "Marko"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].ime", containsString("Marko")));
    }

    @Test
    @DisplayName("GET /api/studenti/search ne zavisi od velikih i malih slova")
    void pretragaNeZavisiOdVelikihSlova() throws Exception {
        mockMvc.perform(get("/api/studenti/search").param("ime", "marko"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    @DisplayName("GET /api/studenti/search vraća praznu listu kada nema rezultata")
    void pretragaBezRezultata() throws Exception {
        mockMvc.perform(get("/api/studenti/search").param("ime", "Nepostojeci"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("GET /api/studenti/smer/{smerId} vraća studente jednog smera")
    void vracaStudentePoSmeru() throws Exception {
        mockMvc.perform(get("/api/studenti/smer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[*].smer.id", everyItem(is(1))));
    }
}
