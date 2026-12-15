package com.techdrop.inventory.messaging;

import com.techdrop.inventory.dto.SaleAnalyticsEvent;
import com.techdrop.inventory.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class StockAlertStreamConsumer {

    private final AnalyticsService analyticsService;

    // =========================================================================
    // TODO [OBJETIVO 5B - Estudiante]:
    // Anotar este método con:
    // @KafkaListener(topics = "${app.kafka.sales-topic}", groupId = "stock-alert-group")
    // para procesar el MISMO flujo de eventos en paralelo de forma independiente
    // y disparar alertas cuando el stock restante sea <= 2.
    // =========================================================================
    public void consumeForStockAlerts(SaleAnalyticsEvent event) {
        analyticsService.evaluateCriticalStockAlert(event);
    }
}