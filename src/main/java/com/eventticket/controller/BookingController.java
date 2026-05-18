package com.eventticket.controller;
import com.eventticket.model.TicketBooking;
import com.eventticket.service.BookingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")

public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/{id}")

    public TicketBooking getBooking(@PathVariable String id) {
        return bookingService.getBookingById(id);
    }

    @GetMapping("/user/{userId}")

    public List<TicketBooking> getUserBookings(@PathVariable String userId) {
        System.out.println("Controller: GET /api/bookings/user/" + userId);
        return bookingService.getBookingsByUserId(userId);
    }

    @PostMapping

    public TicketBooking createBooking(@RequestBody TicketBooking booking) {
        System.out.println("Controller: POST /api/bookings received for User: " + booking.getUserID());
        return bookingService.createBooking(booking);
    }

    @PutMapping("/{id}")

    public TicketBooking updateBooking(@PathVariable String id, @RequestBody TicketBooking booking) {
        booking.setBookingID(id);
        return bookingService.updateBooking(booking);
    }

    @DeleteMapping("/{id}")

    public void deleteBooking(@PathVariable String id) {
        bookingService.cancelBooking(id);
    }

    @PutMapping("/{id}/cancel")

    public void cancelBooking(@PathVariable String id) {
        bookingService.cancelBooking(id);
    }

    @PutMapping("/{id}/status")

    public void updateBookingStatus(@PathVariable String id, @RequestParam String status) {
        bookingService.updateBookingStatus(id, status);
    }
}
