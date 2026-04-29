package com.gaurav.bookstore.service;

import com.gaurav.bookstore.event.OrderPlacedEvent;
import com.gaurav.bookstore.event.OrderStatusUpdatedEvent;
import com.gaurav.bookstore.event.SendEmailEvent;

public interface KafkaConsumerService {

    void consumeOrderPlaced(OrderPlacedEvent event);

    void consumeOrderStatusUpdated(OrderStatusUpdatedEvent event);

    void consumeSendEmail(SendEmailEvent event);
}

