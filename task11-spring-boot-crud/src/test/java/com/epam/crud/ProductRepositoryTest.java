package com.epam.crud;

import com.epam.crud.entity.Product;
import com.epam.crud.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository repo;

    @Test
    void testSaveAndFind() {
        Product p = new Product("Monitor", "Electronics", 299.99);
        Product saved = repo.save(p);

        assertNotNull(saved.getId());
        assertEquals("Monitor", repo.findById(saved.getId()).get().getName());
    }

    @Test
    void testFindByCategory() {
        repo.save(new Product("Desk", "Furniture", 150.0));
        List<Product> list = repo.findByCategory("Furniture");
        assertFalse(list.isEmpty());
    }

    @Test
    void testDelete() {
        Product saved = repo.save(new Product("Mouse", "Electronics", 25.0));
        repo.deleteById(saved.getId());
        assertTrue(repo.findById(saved.getId()).isEmpty());
    }
}
