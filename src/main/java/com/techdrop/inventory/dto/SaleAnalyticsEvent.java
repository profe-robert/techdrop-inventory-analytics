package com.techdrop.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleAnalyticsEvent {
    private Long orderId;
    private Long productId;
    private String productName;
    private Integer quantitySold;
    private Double totalAmount;
    private Integer remainingStock;
    private LocalDateTime timestamp;
}