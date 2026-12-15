package com.techdrop.inventory.messaging;

import com.techdrop.inventory.dto.SaleAnalyticsEvent;
import com.techdrop.inventory.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MetricsStreamConsumer {

    private final AnalyticsService analyticsService;

    // =========================================================================
    // TODO [OBJETIVO 5A - Estudiante]:
    // Anotar este método con:
    // @KafkaListener(topics = "${app.kafka.sales-topic}", groupId = "metrics-aggregator-group")
    // para que este grupo de consumidores agregue las ventas e ingresos en SQLite.
    // =========================================================================
    public void consumeForMetrics(SaleAnalyticsEvent event) {
        analyticsService.recordSaleMetric(event);
    }
}