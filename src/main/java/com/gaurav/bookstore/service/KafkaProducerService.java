package com.gaurav.bookstore.service;

import com.gaurav.bookstore.event.OrderPlacedEvent;
import com.gaurav.bookstore.event.OrderStatusUpdatedEvent;
import com.gaurav.bookstore.event.SendEmailEvent;

public interface KafkaProducerService {

    void publishOrderPlaced(OrderPlacedEvent event);

    void publishOrderStatusUpdated(OrderStatusUpdatedEvent event);

    void publishSendEmail(SendEmailEvent event);
}

