package com.abhi.notification.service;

import com.abhi.notification.client.PreferenceClient;
import com.abhi.notification.client.TemplateClient;
import com.abhi.notification.client.UserClient;
import com.abhi.notification.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Service
public class NotificationPreparationService {
    @Autowired
    UserClient userClient;
    @Autowired
    TemplateClient templateClient;
    @Autowired
    PreferenceClient preferenceClient;

    public String prepareNotification(String userId, String eventType){
        long start = System.currentTimeMillis();

        CompletableFuture<User> user =
                CompletableFuture.supplyAsync(
                        () -> userClient.getUser(userId)
                );

        CompletableFuture<Template> template =
                CompletableFuture.supplyAsync(
                        () -> templateClient.getTemplate(eventType)
                );

        CompletableFuture<Preference> preference =
                CompletableFuture.supplyAsync(
                        () -> preferenceClient.getPreference(userId)
                ).orTimeout(1, TimeUnit.SECONDS).
                exceptionally(ex -> {
                    System.out.println("error: " + ex.getMessage());
                    return new Preference(Channel.EMAIL);
                });

//        CompletableFuture.allOf(
//                preference,
//                template,
//                user
//        ).join();

        CompletableFuture<String> ft1 =
                user.thenApply(u -> {
                    return "welcome " + u.userId();
                });

        CompletableFuture<String> result =
                user.thenCombine(template, (u, t) -> {
                    return "Hello " + u.userId() + ", " + t.message();
                }).thenCombine(preference, (res, p) -> {
                    return res + " via " + p.eventType();
                });

        String notification = result.join();
        long end = System.currentTimeMillis();

        System.out.println(
                "Preparation Time = "
                        + (end - start)
                        + " ms"
        );

       return notification;
    }
}
