package com.epam.crud;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureObservability
public class ProductIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testFullCrudWithJwtAndActuator() throws Exception {
        // 1. Get JWT token
        MvcResult tokenRes = mockMvc.perform(post("/api/auth/token?username=testuser"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode json = objectMapper.readTree(tokenRes.getResponse().getContentAsString());
        String token = json.get("token").asText();

        // 2. Create product
        MvcResult createRes = mockMvc.perform(post("/api/products")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Camera\",\"category\":\"Tech\",\"price\":450.0}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Camera"))
                .andReturn();

        Long id = objectMapper.readTree(createRes.getResponse().getContentAsString()).get("id").asLong();

        // 3. Get all products (Flyway seed data + created)
        mockMvc.perform(get("/api/products")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        // 4. Update product
        mockMvc.perform(put("/api/products/" + id)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Camera Pro\",\"category\":\"Tech\",\"price\":600.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Camera Pro"));

        // 5. Delete product
        mockMvc.perform(delete("/api/products/" + id)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());

        // 6. Check actuator health & prometheus
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));

        mockMvc.perform(get("/actuator/prometheus"))
                .andExpect(status().isOk());
    }
}
