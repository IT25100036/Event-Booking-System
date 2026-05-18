package com.eventticket.service;
import com.eventticket.model.TicketBooking;
import com.eventticket.model.BookingHistory;
import com.eventticket.model.OnlinePayment;
import com.eventticket.model.OfflinePayment;
import com.eventticket.repository.BookingRepository;
import com.eventticket.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Arrays;

@Service

public class BookingService {
    private final BookingRepository bookingRepository;
    private final NotificationService notificationService;
    private final SeatService seatService;
    private final PaymentRepository paymentRepository;

    public BookingService(BookingRepository bookingRepository, NotificationService notificationService, SeatService seatService, PaymentRepository paymentRepository) {
        this.bookingRepository = bookingRepository;
        this.notificationService = notificationService;
        this.seatService = seatService;
        this.paymentRepository = paymentRepository;
    }

    public List<TicketBooking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<TicketBooking> getBookingsByUserId(String userId) {
        return bookingRepository.findByUserId(userId);
    }

    public TicketBooking getBookingById(String id) {
        return bookingRepository.findById(id);
    }

    public TicketBooking createBooking(TicketBooking booking) {

        bookingRepository.saveBooking(booking);
        if (booking.getHistory() != null) {
            bookingRepository.saveBookingHistory(booking.getHistory());
        }

        List<String> seatNums = Arrays.asList(booking.getSeatNumbers().split(","));
        seatService.bookSeats(
            booking.getEventID(),
            booking.getSessionDate(),
            booking.getSessionTime(),
            seatNums
        );

        try {
            String method = booking.getPaymentMethod();
            boolean isCard = method != null &&
                (method.toLowerCase().contains("card") ||
                 method.toLowerCase().contains("credit") ||
                 method.toLowerCase().contains("debit"));

            if (!isCard && booking.getPaymentStatus() != null &&
                    booking.getPaymentStatus().equalsIgnoreCase("PAID")) {
                isCard = true;
            }

            String now = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                             .format(new java.util.Date());
            if (booking.getBookingDateTime() != null && !booking.getBookingDateTime().isEmpty()) {
                try {
                    if (booking.getBookingDateTime().contains("T")) {
                        java.time.Instant instant = java.time.Instant.parse(booking.getBookingDateTime());
                        java.time.LocalDateTime ldt = java.time.LocalDateTime.ofInstant(
                            instant, java.time.ZoneId.systemDefault());
                        now = ldt.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    } else {
                        now = booking.getBookingDateTime();
                    }
                } catch (Exception ignored) {}
            }

            String payDate = now.contains(" ") ? now.substring(0, now.indexOf(" ")) : now;
            String payTime = now.contains(" ") ? now.substring(now.indexOf(" ") + 1) : "";

            String paymentId = "PAY-" + booking.getBookingID();
            int    numSeats  = seatNums.size();

            if (isCard) {

                OnlinePayment onlinePayment = new OnlinePayment();
                onlinePayment.setPaymentId(paymentId);
                onlinePayment.setUserEmail(booking.getUserID());
                onlinePayment.setEventName(booking.getEventName());
                onlinePayment.setAmount(booking.getTotalAmount());
                onlinePayment.setPaymentMethod("CARD");
                onlinePayment.setPaymentDate(payDate);
                onlinePayment.setPaymentTime(payTime);

                onlinePayment.applyDiscount(numSeats);

                onlinePayment.processPayment();

                paymentRepository.save(onlinePayment);

            } else {

                OfflinePayment offlinePayment = new OfflinePayment();
                offlinePayment.setPaymentId(paymentId);
                offlinePayment.setUserEmail(booking.getUserID());
                offlinePayment.setEventName(booking.getEventName());
                offlinePayment.setAmount(booking.getTotalAmount());
                offlinePayment.setPaymentMethod("CASH");
                offlinePayment.setDiscount(0.0);
                offlinePayment.setFinalAmount(booking.getTotalAmount());
                offlinePayment.setPaymentDate(payDate);
                offlinePayment.setPaymentTime(payTime);
                offlinePayment.setPaymentLocation("Venue Ticket Counter");

                offlinePayment.processPayment();

                paymentRepository.save(offlinePayment);
            }

        } catch (Exception e) {
            System.err.println("[BookingService] Error saving payment: " + e.getMessage());
            e.printStackTrace();
        }

        notificationService.sendBookingSuccessNotification(booking.getUserID());
        return booking;
    }

    public TicketBooking updateBooking(TicketBooking booking) {
        bookingRepository.save(booking);
        return booking;
    }

    public void updateBookingStatus(String id, String status) {
        TicketBooking booking = bookingRepository.findById(id);
        if (booking == null) return;

        if (status.equalsIgnoreCase("CANCELLED") && !booking.getBookingStatus().equalsIgnoreCase("CANCELLED")) {
            cancelBooking(id);
        } else if (!status.equalsIgnoreCase("CANCELLED")) {
            bookingRepository.updateBookingStatus(id, status.toUpperCase());
            if (status.equalsIgnoreCase("CONFIRMED")) {
                notificationService.sendBookingConfirmedNotification(booking.getUserID());
            } else if (status.equalsIgnoreCase("PENDING")) {
                notificationService.sendBookingPendingNotification(booking.getUserID());
            }
        }
    }

    public void deleteBooking(String id) {
        bookingRepository.delete(id);
    }

    public void cancelBooking(String id) {
        TicketBooking booking = bookingRepository.findById(id);
        if (booking != null && !booking.getBookingStatus().equals("CANCELLED")) {

            bookingRepository.updateBookingStatus(id, "CANCELLED");

            paymentRepository.cancelPaymentByBookingId(id);

            List<String> seatNums = Arrays.asList(booking.getSeatNumbers().split(","));
            seatService.cancelSeats(
                booking.getEventID(),
                booking.getSessionDate(),
                booking.getSessionTime(),
                seatNums
            );

            BookingHistory history = new BookingHistory(
                "H-" + System.currentTimeMillis(),
                "Booking Cancelled",
                new java.util.Date().toString(),
                "CANCELLED"
            );
            bookingRepository.saveBookingHistory(history);

            notificationService.sendBookingCancelledNotification(booking.getUserID());
        }
    }
}

