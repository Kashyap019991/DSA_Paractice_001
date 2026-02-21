package org.kas.demos.Prac.CodingQuest.DAY23_21_10.NotificationSystem;

public interface Notification {
        String getRecipient();
        String getMessageContent();
        NotificationType getType(); // Enum: EMAIL, SMS, PUSH
        // Add other common attributes like subject, sender, etc. if needed
    }