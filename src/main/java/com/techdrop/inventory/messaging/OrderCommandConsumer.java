package com.techdrop.inventory.messaging;

import com.techdrop.inventory.dto.OrderEventMessage;
import com.techdrop.inventory.dto.SaleAnalyticsEvent;
import com.techdrop.inventory.service.InventoryService;
import com.techdrop.inventory.service.InventoryService.StockReservationResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCommandConsumer {

    private final InventoryService inventoryService;
    private final RabbitTemplate rabbitTemplate;
    private final AnalyticsProducer analyticsProducer;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.confirmed-routing-key}")
    private String confirmedRoutingKey;

    @Value("${app.rabbitmq.rejected-routing-key}")
    private String rejectedRoutingKey;

    // =========================================================================
    // TODO [OBJETIVO 2B - Estudiante]:
    // 1. Anotar este método con @RabbitListener(queues = "${app.rabbitmq.created-queue}")
    // 2. Llamar a inventoryService.tryReserveStock(message) para validar y descontar stock.
    //    (Nota: Si quantity <= 0 lanzará IllegalArgumentException y RabbitMQ lo enviará a DLQ).
    // 3. Si result.reserved() es true:
    //      - Actualizar message.setStatus("CONFIRMED") y message.setReason(result.message())
    //      - Publicar message en RabbitMQ (exchangeName, confirmedRoutingKey)
    //      - Llamar a analyticsProducer.publishSaleEvent(...) con los datos de la venta
    // 4. Si result.reserved() es false:
    //      - Actualizar message.setStatus("REJECTED_OUT_OF_STOCK") y message.setReason(result.message())
    //      - Publicar message en RabbitMQ (exchangeName, rejectedRoutingKey)
    // =========================================================================
    public void consumeOrderCreated(OrderEventMessage message) {
        log.info("Procesando comando de compra en inventario para orden #{}", message.getOrderId());
        StockReservationResult result = inventoryService.tryReserveStock(message);

        if (result.reserved()) {
            message.setStatus("CONFIRMED");
            message.setReason(result.message());
            // TODO: Enviar confirmación por RabbitMQ y publicar evento en Kafka
        } else {
            message.setStatus("REJECTED_OUT_OF_STOCK");
            message.setReason(result.message());
            // TODO: Enviar rechazo por RabbitMQ
        }
    }
}