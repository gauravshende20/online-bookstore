package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.common.PageResponse;
import com.gaurav.bookstore.dto.order.CheckoutRequest;
import com.gaurav.bookstore.dto.order.OrderResponse;
import com.gaurav.bookstore.dto.order.OrderStatusUpdateRequest;

public interface OrderService {

    OrderResponse placeOrder(String userEmail, CheckoutRequest request);

    PageResponse<OrderResponse> getMyOrders(String userEmail, int page, int size);

    OrderResponse getMyOrderById(String userEmail, Long orderId);

    OrderResponse cancelOrder(String userEmail, Long orderId);

    PageResponse<OrderResponse> getAllOrders(int page, int size);

    OrderResponse updateOrderStatus(Long orderId, OrderStatusUpdateRequest request, String adminEmail);
}

