package com.epam.crud;

import com.epam.crud.controller.ProductController;
import com.epam.crud.entity.Product;
import com.epam.crud.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService service;

    @Test
    void testGetAllAuthorized() throws Exception {
        Product p = new Product("Phone", "Tech", 500.0);
        p.setId(1L);
        when(service.getAll()).thenReturn(List.of(p));

        mockMvc.perform(get("/api/products").with(jwt()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Phone"));
    }

    @Test
    void testGetAllUnauthorized() throws Exception {
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testCreateProduct() throws Exception {
        Product p = new Product("Tablet", "Tech", 300.0);
        p.setId(2L);
        when(service.create(any(Product.class))).thenReturn(p);

        mockMvc.perform(post("/api/products")
                        .with(jwt())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Tablet\",\"category\":\"Tech\",\"price\":300.0}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Tablet"));
    }

    @Test
    void testDeleteProduct() throws Exception {
        mockMvc.perform(delete("/api/products/1").with(jwt()))
                .andExpect(status().isNoContent());
    }
}
