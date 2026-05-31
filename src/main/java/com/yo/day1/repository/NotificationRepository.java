package com.yo.day1.repository;

import com.yo.day1.domain.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
    List<Notification> findByRecipientTypeAndRecipientRefIdOrderByCreatedAtDesc(com.yo.day1.domain.enums.NotificationRecipientType recipientType, Long recipientRefId);
}
