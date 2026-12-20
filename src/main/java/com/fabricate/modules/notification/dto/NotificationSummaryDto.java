package com.fabricate.modules.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationSummaryDto {
    private List<NotificationDto> notifications;
    private long unreadCount;
    private Map<String, Long> sectionCounts;
}
