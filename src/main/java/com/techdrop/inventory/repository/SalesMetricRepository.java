package com.techdrop.inventory.repository;

import com.techdrop.inventory.model.SalesMetric;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalesMetricRepository extends JpaRepository<SalesMetric, Long> {
    Optional<SalesMetric> findByProductId(Long productId);
}