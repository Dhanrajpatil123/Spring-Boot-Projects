package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.response.OrderItemResponseDTO;
import com.ecommerce.api.dto.response.OrderResponseDTO;
import com.ecommerce.api.model.Order;
import com.ecommerce.api.model.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderResponseDTO toDto(Order order) {
        if (order == null) {
            return null;
        }

        List<OrderItemResponseDTO> itemDtos = order.getOrderItems().stream()
                .map(this::toItemDto)
                .collect(Collectors.toList());

        return OrderResponseDTO.builder()
                .id(order.getId())
                .userId(order.getUser().getId())
                .userEmail(order.getUser().getEmail())
                .items(itemDtos)
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus().name())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }

    private OrderItemResponseDTO toItemDto(OrderItem item) {
        return OrderItemResponseDTO.builder()
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .subtotal(item.getPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())))
                .build();
    }
}
