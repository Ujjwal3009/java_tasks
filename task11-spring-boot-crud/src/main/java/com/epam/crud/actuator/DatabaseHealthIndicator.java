package com.epam.crud.actuator;

import com.epam.crud.repository.ProductRepository;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class DatabaseHealthIndicator implements HealthIndicator {

    private final ProductRepository repo;

    public DatabaseHealthIndicator(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public Health health() {
        try {
            long count = repo.count();
            return Health.up().withDetail("productsInDb", count).build();
        } catch (Exception e) {
            return Health.down(e).build();
        }
    }
}
