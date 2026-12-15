package com.techdrop.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderEventMessage {
    private Long orderId;
    private Long productId;
    private String productName;
    private String customerName;
    private Integer quantity;
    private Double unitPrice;
    private Double totalAmount;
    private String status;
    private String reason;
}