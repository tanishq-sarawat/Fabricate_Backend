package com.fabricate.modules.notification.controller;

import com.fabricate.modules.notification.dto.ClearSelectedRequest;
import com.fabricate.modules.notification.dto.NotificationSummaryDto;
import com.fabricate.modules.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<NotificationSummaryDto> getNotifications(Principal principal) {
        return ResponseEntity.ok(notificationService.getNotificationsForUser(principal.getName()));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable Long id, Principal principal) {
        notificationService.markAsRead(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/clear-selected")
    public ResponseEntity<Void> clearSelected(@RequestBody ClearSelectedRequest request, Principal principal) {
        notificationService.clearSelected(request.getIds(), principal.getName());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/all")
    public ResponseEntity<Void> clearAll(Principal principal) {
        notificationService.clearAll(principal.getName());
        return ResponseEntity.noContent().build();
    }
}
