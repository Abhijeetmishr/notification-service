package com.abhi.notification.metrices;

import org.springframework.stereotype.Component;

@Component
public class NotificationMetrices {
    private int totalSent = 0;

    public synchronized void incrementSent(){
        totalSent++;
    }

    public int getTotalSent() {
        return totalSent;
    }
}
