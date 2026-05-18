package com.eventticket.controller;
import com.eventticket.model.Seat;
import com.eventticket.service.SeatService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seats")

public class SeatController {
    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @GetMapping("/event/{eventId}")
    public List<Seat> getSeats(
            @PathVariable String eventId,
            @RequestParam String sessionDate,

            @RequestParam String sessionTime) {
        return seatService.getSeatsByEventAndSession(eventId, sessionDate, sessionTime);
    }

    public static class BookSeatsRequest {
        @com.fasterxml.jackson.annotation.JsonProperty("eventID")
        private String eventID;
        @com.fasterxml.jackson.annotation.JsonProperty("sessionDate")
        private String sessionDate;
        @com.fasterxml.jackson.annotation.JsonProperty("sessionTime")
        private String sessionTime;
        @com.fasterxml.jackson.annotation.JsonProperty("seatNumbers")
        private List<String> seatNumbers;

        public String getEventID() {
            return eventID;
        }

    public void setEventID(String eventID) {
        this.eventID = eventID;
    }

    public String getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(String sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getSessionTime() {
        return sessionTime;
    }

    public void setSessionTime(String sessionTime) {
        this.sessionTime = sessionTime;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }
    }

    @PutMapping("/book")

    public void bookSeats(@RequestBody BookSeatsRequest request) {
        seatService.bookSeats(request.getEventID(), request.getSessionDate(), request.getSessionTime(), request.getSeatNumbers());
    }

    @PutMapping("/{id}")

    public Seat updateSeat(@PathVariable String id, @RequestBody Seat seat) {
        return seatService.updateSeat(seat);
    }
}

