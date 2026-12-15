package com.techdrop.inventory.service;

import com.techdrop.inventory.dto.SaleAnalyticsEvent;
import com.techdrop.inventory.model.SalesMetric;
import com.techdrop.inventory.repository.SalesMetricRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final SalesMetricRepository salesMetricRepository;

    @Transactional
    public void recordSaleMetric(SaleAnalyticsEvent event) {
        SalesMetric metric = salesMetricRepository.findByProductId(event.getProductId())
                .orElse(SalesMetric.builder()
                        .productId(event.getProductId())
                        .productName(event.getProductName())
                        .unitsSold(0)
                        .totalRevenue(0.0)
                        .lowStockAlert(false)
                        .build());

        metric.setUnitsSold(metric.getUnitsSold() + event.getQuantitySold());
        metric.setTotalRevenue(metric.getTotalRevenue() + event.getTotalAmount());
        metric.setLastUpdated(LocalDateTime.now());
        salesMetricRepository.save(metric);

        log.info("[MÉTRICAS] Actualizado '{}': {} unidades vendidas | Ingresos: ${}",
                metric.getProductName(), metric.getUnitsSold(), String.format("%.2f", metric.getTotalRevenue()));
    }

    @Transactional
    public void evaluateCriticalStockAlert(SaleAnalyticsEvent event) {
        if (event.getRemainingStock() <= 2) {
            salesMetricRepository.findByProductId(event.getProductId()).ifPresent(metric -> {
                metric.setLowStockAlert(true);
                metric.setLastUpdated(LocalDateTime.now());
                salesMetricRepository.save(metric);
            });
            log.warn("🚨 [ALERTA DE REPOSICIÓN] El producto '{}' (ID: {}) cayó a stock crítico: {} unidades restantes.",
                    event.getProductName(), event.getProductId(), event.getRemainingStock());
        }
    }

    public List<SalesMetric> getAllMetrics() {
        return salesMetricRepository.findAll();
    }
}