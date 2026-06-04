package com.abhi.notification.client;

import com.abhi.notification.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserClient {

    public User getUser(String userId) {

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return new User(
                userId,
                "abhi@gmail.com"
        );
    }
}