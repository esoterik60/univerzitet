package com.univerzitet.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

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
@DisplayName("REST API - /api/departmani")
class DepartmanApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /api/departmani vraća sve departmane")
    void vracaSveDepartmane() throws Exception {
        mockMvc.perform(get("/api/departmani"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].naziv").exists());
    }

    @Test
    @DisplayName("GET /api/departmani/{id} vraća departman po ID-u")
    void vracaDepartmanPoId() throws Exception {
        mockMvc.perform(get("/api/departmani/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv", is("PMF - Matematika")));
    }

    @Test
    @DisplayName("GET /api/departmani/{id} vraća 404 za nepostojeći ID")
    void vraca404ZaNepostojeciId() throws Exception {
        mockMvc.perform(get("/api/departmani/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/departmani kreira novi departman")
    void kreiraNoviDepartman() throws Exception {
        mockMvc.perform(post("/api/departmani")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\": \"ETF\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.naziv", is("ETF")));
    }

    @Test
    @DisplayName("PUT /api/departmani/{id} menja postojeći departman")
    void menjaPostojeciDepartman() throws Exception {
        mockMvc.perform(put("/api/departmani/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\": \"PMF - Matematika i informatika\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv", is("PMF - Matematika i informatika")));
    }

    @Test
    @DisplayName("PUT /api/departmani/{id} vraća 404 za nepostojeći ID")
    void menjaNepostojeciDepartman() throws Exception {
        mockMvc.perform(put("/api/departmani/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\": \"Test\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/departmani/{id} briše departman")
    void briseDepartman() throws Exception {
        mockMvc.perform(delete("/api/departmani/3"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/departmani/3"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/departmani/{id} vraća 404 za nepostojeći ID")
    void briseNepostojeciDepartman() throws Exception {
        mockMvc.perform(delete("/api/departmani/9999"))
                .andExpect(status().isNotFound());
    }
}
