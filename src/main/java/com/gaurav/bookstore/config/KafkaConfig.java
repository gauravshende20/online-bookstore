package com.gaurav.bookstore.config;

import com.gaurav.bookstore.event.OrderPlacedEvent;
import com.gaurav.bookstore.event.OrderStatusUpdatedEvent;
import com.gaurav.bookstore.event.SendEmailEvent;
import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.CommonErrorHandler;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
@RequiredArgsConstructor
public class KafkaConfig {

    private final AppProperties appProperties;

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Bean
    ProducerFactory<String, Object> producerFactory() {
        Map<String, Object> properties = new HashMap<>();
        properties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        properties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        properties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        properties.put(ProducerConfig.ACKS_CONFIG, "all");
        properties.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
        properties.put(ProducerConfig.RETRIES_CONFIG, 10);
        properties.put(ProducerConfig.DELIVERY_TIMEOUT_MS_CONFIG, 120000);
        properties.put(ProducerConfig.REQUEST_TIMEOUT_MS_CONFIG, 30000);
        properties.put(ProducerConfig.MAX_IN_FLIGHT_REQUESTS_PER_CONNECTION, 5);
        properties.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);
        return new DefaultKafkaProducerFactory<>(properties);
    }

    @Bean
    KafkaTemplate<String, Object> kafkaTemplate(ProducerFactory<String, Object> producerFactory) {
        return new KafkaTemplate<>(producerFactory);
    }

    @Bean
    ConsumerFactory<String, OrderPlacedEvent> orderPlacedConsumerFactory() {
        return buildConsumerFactory(OrderPlacedEvent.class);
    }

    @Bean
    ConsumerFactory<String, OrderStatusUpdatedEvent> orderStatusUpdatedConsumerFactory() {
        return buildConsumerFactory(OrderStatusUpdatedEvent.class);
    }

    @Bean
    ConsumerFactory<String, SendEmailEvent> sendEmailConsumerFactory() {
        return buildConsumerFactory(SendEmailEvent.class);
    }

    @Bean
    ConcurrentKafkaListenerContainerFactory<String, OrderPlacedEvent> orderPlacedKafkaListenerContainerFactory(
            KafkaTemplate<String, Object> kafkaTemplate
    ) {
        return buildListenerFactory(orderPlacedConsumerFactory(), kafkaTemplate);
    }

    @Bean
    ConcurrentKafkaListenerContainerFactory<String, OrderStatusUpdatedEvent> orderStatusUpdatedKafkaListenerContainerFactory(
            KafkaTemplate<String, Object> kafkaTemplate
    ) {
        return buildListenerFactory(orderStatusUpdatedConsumerFactory(), kafkaTemplate);
    }

    @Bean
    ConcurrentKafkaListenerContainerFactory<String, SendEmailEvent> sendEmailKafkaListenerContainerFactory(
            KafkaTemplate<String, Object> kafkaTemplate
    ) {
        return buildListenerFactory(sendEmailConsumerFactory(), kafkaTemplate);
    }

    @Bean
    CommonErrorHandler kafkaErrorHandler(KafkaTemplate<String, Object> kafkaTemplate) {
        var recoverer = new DeadLetterPublishingRecoverer(
                kafkaTemplate,
                (record, ex) -> new org.apache.kafka.common.TopicPartition(record.topic() + ".dlt", record.partition())
        );
        var backOff = new FixedBackOff(
                appProperties.getKafka().getRetryBackoffMillis(),
                appProperties.getKafka().getRetryAttempts() - 1L
        );
        return new DefaultErrorHandler(recoverer, backOff);
    }

    @Bean
    NewTopic orderCreatedTopic() {
        return TopicBuilder.name(appProperties.getKafka().getTopics().getOrderCreated())
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic orderUpdatedTopic() {
        return TopicBuilder.name(appProperties.getKafka().getTopics().getOrderUpdated())
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic emailNotificationTopic() {
        return TopicBuilder.name(appProperties.getKafka().getTopics().getEmailNotification())
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic orderCreatedDltTopic() {
        return TopicBuilder.name(appProperties.getKafka().getTopics().getOrderCreated() + ".dlt")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic orderUpdatedDltTopic() {
        return TopicBuilder.name(appProperties.getKafka().getTopics().getOrderUpdated() + ".dlt")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic emailNotificationDltTopic() {
        return TopicBuilder.name(appProperties.getKafka().getTopics().getEmailNotification() + ".dlt")
                .partitions(3)
                .replicas(1)
                .build();
    }

    private <T> ConsumerFactory<String, T> buildConsumerFactory(Class<T> targetType) {
        Map<String, Object> properties = new HashMap<>();
        properties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        properties.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        properties.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        properties.put(ConsumerConfig.GROUP_ID_CONFIG, appProperties.getKafka().getConsumerGroupId());
        properties.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        properties.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        JsonDeserializer<T> jsonDeserializer = new JsonDeserializer<>(targetType);
        jsonDeserializer.addTrustedPackages("com.gaurav.bookstore.event");
        jsonDeserializer.ignoreTypeHeaders();
        jsonDeserializer.setUseTypeMapperForKey(false);

        return new DefaultKafkaConsumerFactory<>(properties, new StringDeserializer(), jsonDeserializer);
    }

    private <T> ConcurrentKafkaListenerContainerFactory<String, T> buildListenerFactory(
            ConsumerFactory<String, T> consumerFactory,
            KafkaTemplate<String, Object> kafkaTemplate
    ) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, T>();
        factory.setConsumerFactory(consumerFactory);
        factory.getContainerProperties().setAckMode(org.springframework.kafka.listener.ContainerProperties.AckMode.RECORD);
        factory.setCommonErrorHandler(kafkaErrorHandler(kafkaTemplate));
        factory.setConcurrency(3);
        return factory;
    }
}
