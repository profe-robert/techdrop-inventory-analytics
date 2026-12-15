package com.techdrop.inventory.service;

import com.techdrop.inventory.dto.OrderEventMessage;
import com.techdrop.inventory.model.Product;
import com.techdrop.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Valida y descuenta stock de forma transaccional.
     * Lanza IllegalArgumentException si el mensaje es inválido (dispara DLQ en RabbitMQ).
     */
    @Transactional
    public StockReservationResult tryReserveStock(OrderEventMessage order) {
        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Cantidad inválida en la orden #" + order.getOrderId()
                    + ". Enviando mensaje a Dead Letter Queue.");
        }

        Product product = productRepository.findById(order.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Producto no existe: ID " + order.getProductId()));

        if (product.getStock() < order.getQuantity()) {
            log.warn("Stock insuficiente para producto '{}' (solicitado: {}, disponible: {})",
                    product.getName(), order.getQuantity(), product.getStock());
            return new StockReservationResult(false, product.getStock(),
                    "Stock insuficiente. Disponible: " + product.getStock());
        }

        int updatedStock = product.getStock() - order.getQuantity();
        product.setStock(updatedStock);
        productRepository.save(product);

        log.info("Stock descontado para '{}': {} -> {}", product.getName(), product.getStock() + order.getQuantity(), updatedStock);
        return new StockReservationResult(true, updatedStock, "Stock reservado con éxito");
    }

    public record StockReservationResult(boolean reserved, int remainingStock, String message) {}
}