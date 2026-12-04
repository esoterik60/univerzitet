package com.univerzitet.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DisplayName("REST API - /api/smerovi")
class SmerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /api/smerovi vraća sve smerove")
    void vracaSveSmerove() throws Exception {
        mockMvc.perform(get("/api/smerovi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    @DisplayName("GET /api/smerovi/{id} vraća smer po ID-u")
    void vracaSmerPoId() throws Exception {
        mockMvc.perform(get("/api/smerovi/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv", is("Informacione tehnologije")));
    }

    @Test
    @DisplayName("GET /api/smerovi/{id} vraća 404 za nepostojeći ID")
    void vraca404ZaNepostojeciId() throws Exception {
        mockMvc.perform(get("/api/smerovi/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/smerovi/search pronalazi smer po nazivu")
    void pretrazujePoNazivu() throws Exception {
        mockMvc.perform(get("/api/smerovi/search").param("naziv", "matem"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].naziv", is("Primenjena matematika")));
    }

    @Test
    @DisplayName("GET /api/smerovi/departman/{id} vraća smerove jednog departmana")
    void vracaSmerovePoDepartmanu() throws Exception {
        mockMvc.perform(get("/api/smerovi/departman/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].departman.id", everyItem(is(1))));
    }

    @Test
    @DisplayName("POST /api/smerovi kreira novi smer")
    void kreiraNoviSmer() throws Exception {
        String noviSmer = """
                {
                  "naziv": "Softversko inženjerstvo",
                  "departman": {"id": 3}
                }
                """;

        mockMvc.perform(post("/api/smerovi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(noviSmer))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.naziv", is("Softversko inženjerstvo")))
                .andExpect(jsonPath("$.departman.id", is(3)));
    }

    @Test
    @DisplayName("PUT /api/smerovi/{id} menja postojeći smer")
    void menjaPostojeciSmer() throws Exception {
        String izmene = """
                {
                  "naziv": "Računarske nauke",
                  "departman": {"id": 2}
                }
                """;

        mockMvc.perform(put("/api/smerovi/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(izmene))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv", is("Računarske nauke")))
                .andExpect(jsonPath("$.departman.id", is(2)));
    }

    @Test
    @DisplayName("PUT /api/smerovi/{id} vraća 404 za nepostojeći ID")
    void menjaNepostojeciSmer() throws Exception {
        mockMvc.perform(put("/api/smerovi/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\": \"Test\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/smerovi/{id} briše smer")
    void briseSmer() throws Exception {
        mockMvc.perform(delete("/api/smerovi/3"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/smerovi/3"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/smerovi/{id} vraća 404 za nepostojeći ID")
    void briseNepostojeciSmer() throws Exception {
        mockMvc.perform(delete("/api/smerovi/9999"))
                .andExpect(status().isNotFound());
    }
}
