package com.fabricate.modules.notification.dto;

import com.fabricate.modules.notification.model.Notification;
import com.fabricate.modules.notification.model.NotificationSection;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDto {
    private Long id;
    private NotificationSection section;
    private String sectionLabel;
    private String title;
    private String message;
    private String link;
    private boolean read;
    private Instant createdAt;

    public static NotificationDto from(Notification n) {
        return NotificationDto.builder()
                .id(n.getId())
                .section(n.getSection())
                .sectionLabel(n.getSection().getLabel())
                .title(n.getTitle())
                .message(n.getMessage())
                .link(n.getLink())
                .read(n.isRead())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
