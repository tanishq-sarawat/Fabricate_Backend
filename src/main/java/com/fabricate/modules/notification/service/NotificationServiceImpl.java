package com.fabricate.modules.notification.service;

import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.notification.dto.NotificationDto;
import com.fabricate.modules.notification.dto.NotificationSummaryDto;
import com.fabricate.modules.notification.model.Notification;
import com.fabricate.modules.notification.model.NotificationSection;
import com.fabricate.modules.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    @Transactional
    public void createNotification(Identity recipient, NotificationSection section, String title, String message, String link) {
        if (recipient == null) {
            return;
        }
        Notification notification = Notification.builder()
                .recipient(recipient)
                .section(section)
                .title(title)
                .message(message)
                .link(link)
                .isRead(false)
                .build();
        notificationRepository.save(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationSummaryDto getNotificationsForUser(String email) {
        List<Notification> entities = notificationRepository.findByRecipient_EmailOrderByCreatedAtDesc(email);
        List<NotificationDto> dtos = entities.stream()
                .map(NotificationDto::from)
                .toList();

        long unreadCount = entities.stream().filter(n -> !n.isRead()).count();
        Map<String, Long> sectionCounts = new LinkedHashMap<>();
        for (Notification n : entities) {
            if (!n.isRead()) {
                String key = n.getSection().name();
                sectionCounts.put(key, sectionCounts.getOrDefault(key, 0L) + 1L);
            }
        }

        return NotificationSummaryDto.builder()
                .notifications(dtos)
                .unreadCount(unreadCount)
                .sectionCounts(sectionCounts)
                .build();
    }

    @Override
    @Transactional
    public void markAsRead(Long notificationId, String email) {
        Notification notification = notificationRepository.findByIdAndRecipient_Email(notificationId, email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification not found"));
        if (!notification.isRead()) {
            notification.setRead(true);
            notificationRepository.save(notification);
        }
    }

    @Override
    @Transactional
    public void clearSelected(List<Long> ids, String email) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        notificationRepository.deleteByIdInAndRecipient_Email(ids, email);
    }

    @Override
    @Transactional
    public void clearAll(String email) {
        notificationRepository.deleteByRecipient_Email(email);
    }
}
