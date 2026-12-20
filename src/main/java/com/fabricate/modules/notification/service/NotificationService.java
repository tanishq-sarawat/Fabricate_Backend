package com.fabricate.modules.notification.service;

import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.notification.dto.NotificationSummaryDto;
import com.fabricate.modules.notification.model.NotificationSection;

import java.util.List;

public interface NotificationService {
    void createNotification(Identity recipient, NotificationSection section, String title, String message, String link);

    NotificationSummaryDto getNotificationsForUser(String email);

    void markAsRead(Long notificationId, String email);

    void clearSelected(List<Long> ids, String email);

    void clearAll(String email);
}
