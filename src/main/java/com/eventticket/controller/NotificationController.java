package com.eventticket.controller;
import com.eventticket.model.Notification;
import com.eventticket.service.NotificationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")

public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/user/{userId}")

    public List<Notification> getUserNotifications(@PathVariable String userId) {
        System.out.println("[BACKEND DEBUG] GET /api/notifications/user/" + userId);
        return notificationService.getNotificationsByUserId(userId);
    }

    @PutMapping("/{id}/read")

    public Notification markAsRead(@PathVariable String id) {
        System.out.println("[BACKEND DEBUG] PUT /api/notifications/" + id + "/read");
        return notificationService.markAsRead(id);
    }

    @DeleteMapping("/{id}")

    public void deleteNotification(@PathVariable String id) {
        System.out.println("[BACKEND DEBUG] DELETE /api/notifications/" + id);
        notificationService.deleteNotification(id);
    }

}
