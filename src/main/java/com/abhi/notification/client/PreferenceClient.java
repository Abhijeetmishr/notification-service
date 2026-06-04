package com.abhi.notification.client;

import com.abhi.notification.model.Channel;
import com.abhi.notification.model.Preference;
import org.springframework.stereotype.Component;

@Component
public class PreferenceClient {

    public Preference getPreference(
            String userId
    ) {

        try {
            Thread.sleep(30000);;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return new Preference(
                Channel.EMAIL
        );
    }
}
