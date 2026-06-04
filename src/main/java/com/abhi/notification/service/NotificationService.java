package com.abhi.notification.service;

import com.abhi.notification.metrices.NotificationMetrices;
import com.abhi.notification.model.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Autowired
    NotificationMetrices notificationMetrices;

    public void send(Notification notification){

        System.out.println(
                "sending notification to "
                + notification.getUserId()
        );

        try {
            Thread.sleep(2);
        } catch (Exception e){
            e.printStackTrace();
        }

        notificationMetrices.incrementSent();
        System.out.println(
                notificationMetrices.getTotalSent()
        );

//        System.out.println(
//                "Sent notification to "
//                        + notification.getUserId()
//        );
    }
}
