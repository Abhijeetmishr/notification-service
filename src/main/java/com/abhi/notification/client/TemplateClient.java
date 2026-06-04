package com.abhi.notification.client;

import com.abhi.notification.model.Template;
import org.springframework.stereotype.Component;

@Component
public class TemplateClient {

    public Template getTemplate(
            String eventType
    ) {

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return new Template(
                "Payment Successful"
        );
    }
}