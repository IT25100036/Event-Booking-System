package com.eventticket.repository;
import com.eventticket.model.Notification;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class NotificationRepository extends BaseRepository {
    private final String FILE_NAME = "notifications.txt";

    public List<Notification> findAll() {
        List<Notification> notifs = new ArrayList<>();
        for (String line : readLines(FILE_NAME)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 7) {
                notifs.add(new Notification(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    parts[5],
                    Boolean.parseBoolean(parts[6])
                ));
            } else if (parts.length >= 6) {
                notifs.add(new Notification(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    "INFO",
                    Boolean.parseBoolean(parts[5])
                ));
            }
        }
        return notifs;
    }

    public List<Notification> findByUserId(String userId) {
        System.out.println("[BACKEND DEBUG] Fetching notifications for userEmail: " + userId);
        List<Notification> res = new ArrayList<>();
        List<Notification> all = findAll();
        for (Notification n : all) {

            if (n.getUserEmail().equals(userId)) res.add(n);
        }
        System.out.println("[BACKEND DEBUG] Found " + res.size() + " notifications for userEmail: " + userId);
        return res;
    }

    public Notification findById(String id) {
        return findAll().stream().filter(n -> n.getNotificationID().equals(id)).findFirst().orElse(null);
    }

    public void save(Notification n) {
        List<Notification> notifs = findAll();
        boolean found = false;
        for (int i = 0; i < notifs.size(); i++) {
            if (notifs.get(i).getNotificationID().equals(n.getNotificationID())) {
                notifs.set(i, n);
                found = true;
                break;
            }
        }
        if (!found) {
            if (n.getNotificationID() == null || n.getNotificationID().isEmpty()) {
                n.setNotificationID(generateNextId(notifs));
            }
            notifs.add(n);
        }
        saveAll(notifs);
    }

    public void delete(String id) {
        List<Notification> notifs = findAll();
        notifs.removeIf(n -> n.getNotificationID().equals(id));
        saveAll(notifs);
    }

    private void saveAll(List<Notification> notifs) {
        String absolutePath = new java.io.File("src/main/resources/data/" + FILE_NAME).getAbsolutePath();
        System.out.println("[BACKEND DEBUG] Saving all notifications to: " + absolutePath);
        List<String> lines = new ArrayList<>();
        for (Notification n : notifs) {
            String line = n.getNotificationID() + "|" + n.getUserEmail() + "|" + n.getTitle() + "|" + n.getMessage() + "|" + n.getNotificationDateTime() + "|" + (n.getType() != null ? n.getType() : "INFO") + "|" + n.isRead();
            System.out.println("[BACKEND DEBUG] Notification line: " + line);
            lines.add(line);
        }
        writeLines(FILE_NAME, lines);
    }

    private String generateNextId(List<Notification> notifs) {
        int max = 1000;
        for (Notification n : notifs) {
            try {
                int id = Integer.parseInt(n.getNotificationID().substring(1));
                if (id > max) max = id;
            } catch (Exception e) {}
        }
        return "N" + (max + 1);
    }
}

