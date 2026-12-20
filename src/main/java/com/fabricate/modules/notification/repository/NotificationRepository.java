package com.fabricate.modules.notification.repository;

import com.fabricate.modules.notification.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipient_EmailOrderByCreatedAtDesc(String email);

    Optional<Notification> findByIdAndRecipient_Email(Long id, String email);

    long countByRecipient_EmailAndIsReadFalse(String email);

    void deleteByRecipient_Email(String email);

    void deleteByIdInAndRecipient_Email(List<Long> ids, String email);
}
