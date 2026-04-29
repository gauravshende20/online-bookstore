package com.gaurav.bookstore.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private final Jwt jwt = new Jwt();
    private final FileStorage fileStorage = new FileStorage();
    private final Kafka kafka = new Kafka();

    @Getter
    @Setter
    public static class Jwt {
        @NotBlank
        private String secret;

        @Min(60000)
        private long expirationMillis = 3600000;
    }

    @Getter
    @Setter
    public static class FileStorage {
        @NotBlank
        private String uploadDir;
    }

    @Getter
    @Setter
    public static class Kafka {
        @NotBlank
        private String consumerGroupId = "bookstore-backend";

        @Min(1)
        private int retryAttempts = 3;

        @Min(100)
        private long retryBackoffMillis = 1000;

        private final Topics topics = new Topics();

        @Getter
        @Setter
        public static class Topics {
            @NotBlank
            private String orderCreated = "order-created";

            @NotBlank
            private String orderUpdated = "order-updated";

            @NotBlank
            private String emailNotification = "email-notification";
        }
    }
}
