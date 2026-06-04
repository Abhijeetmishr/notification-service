package com.abhi.notification.worker;

import com.abhi.notification.model.Notification;
import com.abhi.notification.queue.NotificationQueue;
import com.abhi.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class NotificationWorker implements Runnable {
    private final NotificationService notificationService;
//    private volatile boolean running = true;

    @Override
    public void run(){
        while(true) {
            try {
                Notification notification = NotificationQueue.queue.take();
                notificationService.send(notification);
            } catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}
