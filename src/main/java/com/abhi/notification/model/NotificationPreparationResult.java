package com.abhi.notification.model;

public record NotificationPreparationResult(
        User user,
        Template template,
        Preference preference
) {}