package com.epam.crud.service;

import com.epam.crud.entity.Product;
import com.epam.crud.repository.ProductRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final Counter createdCounter;
    private final Counter fetchedCounter;

    public ProductService(ProductRepository repo, MeterRegistry meterRegistry) {
        this.repo = repo;
        this.createdCounter = Counter.builder("products_created_total")
                .description("Total products created")
                .register(meterRegistry);
        this.fetchedCounter = Counter.builder("products_fetched_total")
                .description("Total product fetches")
                .register(meterRegistry);
    }

    public List<Product> getAll() {
        fetchedCounter.increment();
        return repo.findAll();
    }

    public Product getById(Long id) {
        fetchedCounter.increment();
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public Product create(Product p) {
        createdCounter.increment();
        return repo.save(p);
    }

    public Product update(Long id, Product p) {
        Optional<Product> opt = repo.findById(id);
        if (opt.isEmpty()) {
            throw new RuntimeException("Product not found: " + id);
        }
        Product existing = opt.get();
        existing.setName(p.getName());
        existing.setCategory(p.getCategory());
        existing.setPrice(p.getPrice());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Product not found: " + id);
        }
        repo.deleteById(id);
    }
}
