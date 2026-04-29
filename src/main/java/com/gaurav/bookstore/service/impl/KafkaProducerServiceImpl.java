package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.config.AppProperties;
import com.gaurav.bookstore.event.OrderPlacedEvent;
import com.gaurav.bookstore.event.OrderStatusUpdatedEvent;
import com.gaurav.bookstore.event.SendEmailEvent;
import com.gaurav.bookstore.service.KafkaProducerService;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerServiceImpl implements KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final AppProperties appProperties;

    @Override
    public void publishOrderPlaced(OrderPlacedEvent event) {
        send(appProperties.getKafka().getTopics().getOrderCreated(), event.orderNumber(), event);
    }

    @Override
    public void publishOrderStatusUpdated(OrderStatusUpdatedEvent event) {
        send(appProperties.getKafka().getTopics().getOrderUpdated(), event.orderNumber(), event);
    }

    @Override
    public void publishSendEmail(SendEmailEvent event) {
        send(appProperties.getKafka().getTopics().getEmailNotification(), event.recipient(), event);
    }

    private void send(String topic, String key, Object payload) {
        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, key, payload);
        future.whenComplete((result, throwable) -> {
            if (throwable != null) {
                log.error("Failed to publish message to topic={} key={}", topic, key, throwable);
                return;
            }

            var metadata = result.getRecordMetadata();
            log.info(
                    "Published message to topic={} partition={} offset={} key={}",
                    metadata.topic(),
                    metadata.partition(),
                    metadata.offset(),
                    key
            );
        });
    }
}

