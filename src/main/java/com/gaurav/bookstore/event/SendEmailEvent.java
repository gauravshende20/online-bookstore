package com.gaurav.bookstore.event;

import java.util.Map;

public record SendEmailEvent(
        String recipient,
        String subject,
        String templateName,
        Map<String, Object> templateVariables
) {
}

