package com.epam.crud;

import com.epam.crud.entity.Product;
import com.epam.crud.repository.ProductRepository;
import com.epam.crud.service.ProductService;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repo;

    private ProductService service;

    @BeforeEach
    void setUp() {
        service = new ProductService(repo, new SimpleMeterRegistry());
    }

    @Test
    void testGetAll() {
        when(repo.findAll()).thenReturn(Arrays.asList(new Product("A", "Cat", 10.0)));
        List<Product> res = service.getAll();
        assertEquals(1, res.size());
        verify(repo).findAll();
    }

    @Test
    void testGetByIdFound() {
        Product p = new Product("Book", "Books", 15.0);
        p.setId(1L);
        when(repo.findById(1L)).thenReturn(Optional.of(p));

        Product res = service.getById(1L);
        assertEquals("Book", res.getName());
    }

    @Test
    void testGetByIdNotFound() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getById(99L));
    }

    @Test
    void testCreate() {
        Product p = new Product("Pen", "Office", 2.0);
        when(repo.save(any(Product.class))).thenReturn(p);
        Product created = service.create(p);
        assertEquals("Pen", created.getName());
    }

    @Test
    void testDelete() {
        when(repo.existsById(1L)).thenReturn(true);
        service.delete(1L);
        verify(repo).deleteById(1L);
    }
}
