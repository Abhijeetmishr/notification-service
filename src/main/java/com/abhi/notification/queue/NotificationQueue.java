package com.abhi.notification.queue;

import com.abhi.notification.model.Notification;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class NotificationQueue {
    public static final BlockingQueue<Notification> queue =
            new LinkedBlockingQueue<>();
}
