package com.eventticket.service;
import com.eventticket.model.Seat;
import com.eventticket.repository.SeatRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class SeatService {
    private final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public List<Seat> getSeatsByEventAndSession(String eventId, String sessionDate, String sessionTime) {
        return seatRepository.findByEventAndSession(eventId, sessionDate, sessionTime);
    }

    public void bookSeats(String eventId, String sessionDate, String sessionTime, List<String> seatNumbers) {
        seatRepository.bookSeats(eventId, sessionDate, sessionTime, seatNumbers);
    }

    public void cancelSeats(String eventId, String sessionDate, String sessionTime, List<String> seatNumbers) {
        seatRepository.cancelSeats(eventId, sessionDate, sessionTime, seatNumbers);
    }

    public Seat updateSeat(Seat seat) {
        seatRepository.save(seat);
        return seat;
    }
}

