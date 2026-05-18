package com.eventticket.repository;
import com.eventticket.model.TicketBooking;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class BookingRepository extends BaseRepository {
    private final String FILE_NAME = "bookings.txt";
    private final String HISTORY_FILE = "bookinghistory.txt";

    public List<TicketBooking> findAll() {
        List<TicketBooking> bookings = new ArrayList<>();
        for (String line : readLines(FILE_NAME)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 13) {

                bookings.add(new TicketBooking(
                    parts[0], parts[1], parts[2], parts[3], parts[4],
                    parts[5], parts[6], Integer.parseInt(parts[7]),
                    Double.parseDouble(parts[8]), parts[9], parts[10], parts[11], parts[12]
                ));
            }
        }
        return bookings;
    }

    public List<TicketBooking> getBookingsByUserId(String userId) {
        System.out.println("Backend: Searching bookings for User ID: " + userId);
        List<TicketBooking> res = new ArrayList<>();
        List<TicketBooking> all = findAll();
        for (TicketBooking b : all) {
            if (b.getUserID().equals(userId)) {
                res.add(b);
            }
        }
        System.out.println("Backend: Found " + res.size() + " bookings for User ID: " + userId);
        return res;
    }

    public List<TicketBooking> findByUserId(String userId) {
        return getBookingsByUserId(userId);
    }

    public TicketBooking findById(String id) {
        return findAll().stream().filter(b -> b.getBookingID().equals(id)).findFirst().orElse(null);
    }

    public void saveBooking(TicketBooking b) {
        System.out.println("Backend: Saving booking for User ID: " + b.getUserID());
        String line = b.getBookingID() + "|" + b.getUserID() + "|" + b.getEventID() + "|" + b.getEventName() + "|" +
                     b.getSessionDate() + "|" + b.getSessionTime() + "|" + b.getSeatNumbers() + "|" +
                     b.getNumberOfSeats() + "|" + b.getTotalAmount() + "|" + b.getPaymentMethod() + "|" +
                     b.getPaymentStatus() + "|" + b.getBookingStatus() + "|" + b.getBookingDateTime();
        System.out.println("Backend: Appending line: " + line);
        appendLine(FILE_NAME, line);
    }

    public void saveBookingHistory(com.eventticket.model.BookingHistory h) {
        String line = h.getHistoryID() + "|" + h.getAction() + "|" + h.getActionDateTime() + "|" + h.getStatus();
        appendLine(HISTORY_FILE, line);
    }

    public void save(TicketBooking b) {
        saveBooking(b);
    }

    public void delete(String id) {

        updateBookingStatus(id, "CANCELLED");
    }

    public void updateBookingStatus(String bookingId, String newStatus) {
        List<TicketBooking> bookings = findAll();
        boolean updated = false;
        for (TicketBooking b : bookings) {
            if (b.getBookingID().equals(bookingId)) {
                b.setBookingStatus(newStatus);
                updated = true;
            }
        }
        if (updated) {
            saveAll(bookings);
        }
    }

    private void saveAll(List<TicketBooking> bookings) {
        List<String> lines = new ArrayList<>();
        for (TicketBooking b : bookings) {
            lines.add(b.getBookingID() + "|" + b.getUserID() + "|" + b.getEventID() + "|" + b.getEventName() + "|" +
                     b.getSessionDate() + "|" + b.getSessionTime() + "|" + b.getSeatNumbers() + "|" +
                     b.getNumberOfSeats() + "|" + b.getTotalAmount() + "|" + b.getPaymentMethod() + "|" +
                     b.getPaymentStatus() + "|" + b.getBookingStatus() + "|" + b.getBookingDateTime());
        }
        writeLines(FILE_NAME, lines);
    }

}
