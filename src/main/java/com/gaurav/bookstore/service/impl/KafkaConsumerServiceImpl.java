package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.event.OrderPlacedEvent;
import com.gaurav.bookstore.event.OrderStatusUpdatedEvent;
import com.gaurav.bookstore.event.SendEmailEvent;
import com.gaurav.bookstore.service.KafkaConsumerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumerServiceImpl implements KafkaConsumerService {

    @Override
    @KafkaListener(
            topics = "${app.kafka.topics.order-created}",
            groupId = "${app.kafka.consumer-group-id}",
            containerFactory = "orderPlacedKafkaListenerContainerFactory"
    )
    public void consumeOrderPlaced(OrderPlacedEvent event) {
        log.info(
                "Consumed order placed event for orderNumber={} customerEmail={} totalAmount={}",
                event.orderNumber(),
                event.customerEmail(),
                event.totalAmount()
        );
    }

    @Override
    @KafkaListener(
            topics = "${app.kafka.topics.order-updated}",
            groupId = "${app.kafka.consumer-group-id}",
            containerFactory = "orderStatusUpdatedKafkaListenerContainerFactory"
    )
    public void consumeOrderStatusUpdated(OrderStatusUpdatedEvent event) {
        log.info(
                "Consumed order status updated event for orderNumber={} status={} updatedBy={}",
                event.orderNumber(),
                event.currentStatus(),
                event.updatedBy()
        );
    }

    @Override
    @KafkaListener(
            topics = "${app.kafka.topics.email-notification}",
            groupId = "${app.kafka.consumer-group-id}",
            containerFactory = "sendEmailKafkaListenerContainerFactory"
    )
    public void consumeSendEmail(SendEmailEvent event) {
        log.info(
                "Consumed email event for recipient={} template={}",
                event.recipient(),
                event.templateName()
        );
    }
}
