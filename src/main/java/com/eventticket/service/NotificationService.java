package com.eventticket.service;
import com.eventticket.model.Notification;
import com.eventticket.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service

public class NotificationService {
    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getNotificationsByUserId(String userId) {
        return notificationRepository.findByUserId(userId);
    }

    public Notification markAsRead(String id) {
        Notification n = notificationRepository.findById(id);
        if (n != null) {
            n.setRead(true);
            notificationRepository.save(n);
        }
        return n;
    }

    public void deleteNotification(String id) {
        notificationRepository.delete(id);
    }

    public void sendBookingSuccessNotification(String userId) {
        Notification n = new Notification();
        n.setUserEmail(userId);
        n.setTitle("E-Ticket Booked");
        n.setMessage("Booking Successful: You have successfully booked your e-ticket.");
        n.setType("SUCCESS");
        n.setNotificationDateTime(LocalDateTime.now().toString());
        n.setRead(false);
        notificationRepository.save(n);
    }

    public void sendBookingCancelledNotification(String userId) {
        Notification n = new Notification();
        n.setUserEmail(userId);
        n.setTitle("Booking Cancelled");
        n.setMessage("Your booking has been cancelled by admin.");
        n.setType("INFO");
        n.setNotificationDateTime(LocalDateTime.now().toString());
        n.setRead(false);
        notificationRepository.save(n);
    }

    public void sendBookingConfirmedNotification(String userId) {
        Notification n = new Notification();
        n.setUserEmail(userId);
        n.setTitle("Booking Confirmed");
        n.setMessage("Your booking has been confirmed.");
        n.setType("SUCCESS");
        n.setNotificationDateTime(LocalDateTime.now().toString());
        n.setRead(false);
        notificationRepository.save(n);
    }

    public void sendBookingPendingNotification(String userId) {
        Notification n = new Notification();
        n.setUserEmail(userId);
        n.setTitle("Booking Pending");
        n.setMessage("Your booking is pending approval.");
        n.setType("INFO");
        n.setNotificationDateTime(LocalDateTime.now().toString());
        n.setRead(false);
        notificationRepository.save(n);
    }

    public void sendRegistrationNotification(String userEmail) {
        Notification n = new Notification();
        n.setUserEmail(userEmail);
        n.setTitle("Account Created");
        n.setMessage("Your account has been registered successfully.");
        n.setType("SUCCESS");
        n.setNotificationDateTime(LocalDateTime.now().toString());
        n.setRead(false);
        notificationRepository.save(n);
    }

    public void sendLoginNotification(String userEmail) {
        Notification n = new Notification();
        n.setUserEmail(userEmail);
        n.setTitle("Login Successful");
        n.setMessage("You logged into your account successfully.");
        n.setType("INFO");
        n.setNotificationDateTime(LocalDateTime.now().toString());
        n.setRead(false);
        notificationRepository.save(n);
    }
}

