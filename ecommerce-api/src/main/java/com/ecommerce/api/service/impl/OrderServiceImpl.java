package com.ecommerce.api.service.impl;

import com.ecommerce.api.dto.request.OrderItemRequestDTO;
import com.ecommerce.api.dto.request.OrderRequestDTO;
import com.ecommerce.api.dto.request.UpdateOrderStatusRequestDTO;
import com.ecommerce.api.dto.response.OrderResponseDTO;
import com.ecommerce.api.dto.response.PageResponseDTO;
import com.ecommerce.api.exception.custom.InsufficientStockException;
import com.ecommerce.api.exception.custom.InvalidOrderStateException;
import com.ecommerce.api.exception.custom.ResourceNotFoundException;
import com.ecommerce.api.exception.custom.UnauthorizedActionException;
import com.ecommerce.api.mapper.OrderMapper;
import com.ecommerce.api.model.*;
import com.ecommerce.api.repository.OrderRepository;
import com.ecommerce.api.repository.ProductRepository;
import com.ecommerce.api.repository.UserRepository;
import com.ecommerce.api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;

    /** Statuses from which a customer (or admin) is still allowed to cancel. */
    private static final Set<OrderStatus> CANCELLABLE_STATUSES = EnumSet.of(OrderStatus.PENDING, OrderStatus.CONFIRMED);

    @Override
    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO request, String userEmail) {
        User user = findUserOrThrow(userEmail);

        Order order = Order.builder()
                .user(user)
                .status(OrderStatus.PENDING)
                .build();

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequestDTO itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product", "id", itemRequest.getProductId()));

            if (product.getStock() < itemRequest.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock for product '" + product.getName() + "'. Available: "
                                + product.getStock() + ", requested: " + itemRequest.getQuantity());
            }

            // Decrement stock
            product.setStock(product.getStock() - itemRequest.getQuantity());
            productRepository.save(product);

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .price(product.getPrice()) // snapshot price at time of order
                    .build();

            order.addOrderItem(orderItem);
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())));
        }

        order.setTotalAmount(total);

        Order saved = orderRepository.save(order);
        return orderMapper.toDto(saved);
    }

    @Override
    public PageResponseDTO<OrderResponseDTO> getMyOrders(String userEmail, Pageable pageable) {
        User user = findUserOrThrow(userEmail);
        Page<Order> page = orderRepository.findByUserId(user.getId(), pageable);
        return PageResponseDTO.from(page.map(orderMapper::toDto));
    }

    @Override
    public OrderResponseDTO getOrderById(Long orderId, String userEmail, boolean isAdmin) {
        Order order = findOrderOrThrow(orderId);
        assertOwnerOrAdmin(order, userEmail, isAdmin);
        return orderMapper.toDto(order);
    }

    @Override
    @Transactional
    public OrderResponseDTO cancelOrder(Long orderId, String userEmail, boolean isAdmin) {
        Order order = findOrderOrThrow(orderId);
        assertOwnerOrAdmin(order, userEmail, isAdmin);

        if (!CANCELLABLE_STATUSES.contains(order.getStatus())) {
            throw new InvalidOrderStateException(
                    "Order in status '" + order.getStatus() + "' cannot be cancelled");
        }

        // Restock the products
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        }

        order.setStatus(OrderStatus.CANCELLED);
        Order updated = orderRepository.save(order);
        return orderMapper.toDto(updated);
    }

    @Override
    public PageResponseDTO<OrderResponseDTO> getAllOrders(Pageable pageable) {
        Page<Order> page = orderRepository.findAll(pageable);
        return PageResponseDTO.from(page.map(orderMapper::toDto));
    }

    @Override
    @Transactional
    public OrderResponseDTO updateOrderStatus(Long orderId, UpdateOrderStatusRequestDTO request) {
        Order order = findOrderOrThrow(orderId);

        if (order.getStatus() == OrderStatus.CANCELLED || order.getStatus() == OrderStatus.DELIVERED) {
            throw new InvalidOrderStateException(
                    "Order in status '" + order.getStatus() + "' cannot transition to '" + request.getStatus() + "'");
        }

        order.setStatus(request.getStatus());
        Order updated = orderRepository.save(order);
        return orderMapper.toDto(updated);
    }

    private void assertOwnerOrAdmin(Order order, String userEmail, boolean isAdmin) {
        if (!isAdmin && !order.getUser().getEmail().equalsIgnoreCase(userEmail)) {
            throw new UnauthorizedActionException("You do not have permission to access this order");
        }
    }

    private User findUserOrThrow(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    private Order findOrderOrThrow(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }
}
