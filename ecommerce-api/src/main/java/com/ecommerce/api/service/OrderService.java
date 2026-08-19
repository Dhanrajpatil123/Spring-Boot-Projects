package com.ecommerce.api.service;

import com.ecommerce.api.dto.request.OrderRequestDTO;
import com.ecommerce.api.dto.request.UpdateOrderStatusRequestDTO;
import com.ecommerce.api.dto.response.OrderResponseDTO;
import com.ecommerce.api.dto.response.PageResponseDTO;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    /** Places a new order for the currently authenticated user. */
    OrderResponseDTO placeOrder(OrderRequestDTO request, String userEmail);

    /** Returns paginated orders belonging to the given user. */
    PageResponseDTO<OrderResponseDTO> getMyOrders(String userEmail, Pageable pageable);

    /** Returns a single order - only the owner or an ADMIN may view it. */
    OrderResponseDTO getOrderById(Long orderId, String userEmail, boolean isAdmin);

    /** Cancels an order - only the owner (while PENDING/CONFIRMED) or an ADMIN may cancel it. */
    OrderResponseDTO cancelOrder(Long orderId, String userEmail, boolean isAdmin);

    /** Admin-only: returns all orders in the system, paginated. */
    PageResponseDTO<OrderResponseDTO> getAllOrders(Pageable pageable);

    /** Admin-only: transitions an order to a new status. */
    OrderResponseDTO updateOrderStatus(Long orderId, UpdateOrderStatusRequestDTO request);
}
