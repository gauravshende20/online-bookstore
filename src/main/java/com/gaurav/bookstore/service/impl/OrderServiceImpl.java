package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.common.PageResponse;
import com.gaurav.bookstore.dto.order.CheckoutRequest;
import com.gaurav.bookstore.dto.order.OrderItemResponse;
import com.gaurav.bookstore.dto.order.OrderResponse;
import com.gaurav.bookstore.dto.order.OrderStatusUpdateRequest;
import com.gaurav.bookstore.service.OrderService;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public OrderResponse placeOrder(String userEmail, CheckoutRequest request) {
        return sampleOrder(1L, userEmail, "PENDING", request.shippingAddress(), request.billingAddress());
    }

    @Override
    public PageResponse<OrderResponse> getMyOrders(String userEmail, int page, int size) {
        return new PageResponse<>(page, size, 1, 1, List.of(sampleOrder(1L, userEmail, "PENDING", "Shipping Address", "Billing Address")));
    }

    @Override
    public OrderResponse getMyOrderById(String userEmail, Long orderId) {
        return sampleOrder(orderId, userEmail, "PENDING", "Shipping Address", "Billing Address");
    }

    @Override
    public OrderResponse cancelOrder(String userEmail, Long orderId) {
        return sampleOrder(orderId, userEmail, "CANCELLED", "Shipping Address", "Billing Address");
    }

    @Override
    public PageResponse<OrderResponse> getAllOrders(int page, int size) {
        return new PageResponse<>(page, size, 1, 1, List.of(sampleOrder(1L, "customer@bookstore.com", "PROCESSING", "Shipping Address", "Billing Address")));
    }

    @Override
    public OrderResponse updateOrderStatus(Long orderId, OrderStatusUpdateRequest request, String adminEmail) {
        return sampleOrder(orderId, adminEmail, request.status(), "Shipping Address", "Billing Address");
    }

    private OrderResponse sampleOrder(Long orderId, String userEmail, String status, String shippingAddress, String billingAddress) {
        var item = new OrderItemResponse(1L, 1001L, "Sample Book", 2, BigDecimal.valueOf(29.99), BigDecimal.valueOf(59.98));
        return new OrderResponse(
                orderId,
                "ORD-20260428-000" + orderId,
                userEmail,
                status,
                BigDecimal.valueOf(59.98),
                shippingAddress,
                billingAddress,
                List.of(item),
                Instant.now()
        );
    }
}

