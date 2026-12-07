package org.example.university.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DisciplineControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllDisciplines_returnsSeededDisciplines() throws Exception {
        mockMvc.perform(get("/disciplines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").exists());
    }
}
