package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.Order;
import com.devanktu.pos_system.domain.Product;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderItemDto {

    private Long id;

    private Integer quantity;

    private Double price;

    private ProductDto product;
    private Long productId;

    private Long orderId;

}
