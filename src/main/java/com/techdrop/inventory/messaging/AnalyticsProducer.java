package com.techdrop.inventory.messaging;

import com.techdrop.inventory.dto.SaleAnalyticsEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AnalyticsProducer {

    private final KafkaTemplate<String, SaleAnalyticsEvent> kafkaTemplate;

    @Value("${app.kafka.sales-topic}")
    private String salesTopic;

    public void publishSaleEvent(SaleAnalyticsEvent event) {
        // =====================================================================
        // TODO [OBJETIVO 4B - Estudiante]:
        // Publicar 'event' en el tópico 'salesTopic' usando kafkaTemplate.send(...)
        // IMPORTANTE: Pasar String.valueOf(event.getProductId()) como KEY del mensaje
        // para garantizar orden por producto dentro de las particiones de Kafka.
        // =====================================================================
        log.warn("[PENDIENTE IMPLEMENTAR] AnalyticsProducer no publicó la venta de la orden #{} en Kafka",
                event.getOrderId());
    }
}