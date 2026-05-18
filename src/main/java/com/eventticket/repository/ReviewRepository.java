package com.eventticket.repository;
import com.eventticket.model.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class ReviewRepository extends BaseRepository {
    private final String FILE_NAME = "reviews.txt";

    public List<Review> findAll() {
        List<Review> reviews = new ArrayList<>();
        for (String line : readLines(FILE_NAME)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 9) {
                Review r = new Review();
                r.setReviewID(parts[0]);

                if (parts[7].equals("VERIFIED") || parts[7].equals("PUBLIC")) {

                    r.setUserName(parts[1]);
                    r.setUserEmail(parts[2]);
                    r.setEventID(parts[3]);
                    r.setEventName(parts[4]);
                    r.setRating(Integer.parseInt(parts[5]));
                    r.setComment(parts[6]);
                    r.setReviewType(parts[7]);
                    r.setReviewDate(parts[8]);
                } else {

                    r.setUserEmail(parts[1]);
                    r.setUserName(parts[2]);
                    r.setEventID(parts[3]);
                    r.setEventName(parts[4]);
                    r.setRating(Integer.parseInt(parts[5]));
                    r.setComment(parts[6]);
                    r.setReviewDate(parts[7]);
                    r.setReviewType(parts[8]);
                }
                reviews.add(r);
            } else if (parts.length >= 6) {

                String eventId = parts[0];
                String reviewId = parts[1];
                int rating = Integer.parseInt(parts[2]);
                String comment = parts[3];
                String date = parts[4];
                String type = parts[5];
                String compId = eventId + "_" + reviewId;
                String guestOrBooking = parts.length > 6 ? parts[6] : "Guest User";

                Review r = new Review();
                r.setReviewID(compId);
                r.setUserEmail("legacy@example.com");
                r.setUserName(type.equals("VERIFIED") ? "Verified User" : guestOrBooking);
                r.setEventID(eventId);
                r.setEventName("Legacy Event");
                r.setRating(rating);
                r.setComment(comment);
                r.setReviewDate(date);
                r.setReviewType(type);
                reviews.add(r);
            }
        }
        return reviews;
    }

    public List<Review> findByEventId(String eventId) {
        List<Review> res = new ArrayList<>();
        for (Review r : findAll()) {
            if (r.getReviewID().startsWith(eventId + "_") || (r.getEventID() != null && r.getEventID().equals(eventId))) {
                res.add(r);
            }
        }
        return res;
    }

    public void save(Review r) {
        List<Review> reviews = findAll();
        reviews.removeIf(rev -> rev.getReviewID().equals(r.getReviewID()));
        reviews.add(r);
        saveAll(reviews);
    }

    public void delete(String id) {
        List<Review> reviews = findAll();
        reviews.removeIf(r -> r.getReviewID().equals(id));
        saveAll(reviews);
    }

    private void saveAll(List<Review> reviews) {
        List<String> lines = new ArrayList<>();
        for (Review r : reviews) {
            String email = r.getUserEmail() != null ? r.getUserEmail() : "guest@example.com";
            String name = r.getUserName() != null ? r.getUserName() : "Guest User";
            String evId = r.getEventID() != null ? r.getEventID() : "";
            String evName = r.getEventName() != null ? r.getEventName() : "";
            String revType = r.getReviewType() != null ? r.getReviewType() : "PUBLIC";
            String date = r.getReviewDate() != null ? r.getReviewDate() : "";

            String line = r.getReviewID() + "|" +
                          name + "|" +
                          email + "|" +
                          evId + "|" +
                          evName + "|" +
                          r.getRating() + "|" +
                          r.getComment() + "|" +
                          revType + "|" +
                          date;
            lines.add(line);
        }
        writeLines(FILE_NAME, lines);
    }
}
