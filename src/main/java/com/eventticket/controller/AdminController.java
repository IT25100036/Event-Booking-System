package com.eventticket.controller;
import com.eventticket.model.*;
import com.eventticket.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")

public class AdminController {
    private final BookingService bookingService;
    private final PaymentService paymentService;
    private final ReviewService reviewService;
    private final SupportDeskService supportDeskService;

    public AdminController(BookingService bookingService, PaymentService paymentService, ReviewService reviewService, SupportDeskService supportDeskService) {
        this.bookingService = bookingService;
        this.paymentService = paymentService;
        this.reviewService = reviewService;
        this.supportDeskService = supportDeskService;
    }

    @GetMapping("/revenue")

    public double getRevenue() {

        return paymentService.getAllPayments().stream()
                .filter(p -> {
                    String status = p.getPaymentStatus();
                    return "SUCCESS".equalsIgnoreCase(status)
                        || "PAID".equalsIgnoreCase(status);
                })
                .mapToDouble(Payment::getFinalAmount)
                .sum();
    }

    @GetMapping("/bookings")

    public List<TicketBooking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/payments")

    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/payment-stats")

    public Map<String, Object> getPaymentStats() {
        List<Payment> all = paymentService.getAllPayments();

        long successCount   = 0;
        long pendingCount   = 0;
        long failedCount    = 0;
        long cancelledCount = 0;
        double totalRevenue = 0.0;

        for (Payment p : all) {
            String status = p.getPaymentStatus() != null ? p.getPaymentStatus().toUpperCase() : "";
            switch (status) {
                case "SUCCESS":
                case "PAID":
                    successCount++;
                    totalRevenue += p.getFinalAmount();
                    break;
                case "PENDING":
                    pendingCount++;
                    break;
                case "FAILED":
                    failedCount++;
                    break;
                case "CANCELLED":
                    cancelledCount++;
                    break;
            }
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRevenue",   totalRevenue);
        stats.put("successCount",   successCount);
        stats.put("pendingCount",   pendingCount);
        stats.put("failedCount",    failedCount);
        stats.put("cancelledCount", cancelledCount);
        stats.put("totalPayments",  all.size());
        return stats;
    }

    @GetMapping("/reviews")

    public List<Review> getAllReviews() {
        return reviewService.getAllReviews();
    }

    @GetMapping("/support")

    public List<SupportDesk> getAllSupportTickets() {
        return supportDeskService.getAllTickets();
    }
}
