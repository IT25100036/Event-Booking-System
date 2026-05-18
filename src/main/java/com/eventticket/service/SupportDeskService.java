package com.eventticket.service;
import com.eventticket.model.SupportDesk;
import com.eventticket.repository.SupportDeskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class SupportDeskService {
    private final SupportDeskRepository supportDeskRepository;

    public SupportDeskService(SupportDeskRepository supportDeskRepository) {
        this.supportDeskRepository = supportDeskRepository;
    }

    public List<SupportDesk> getAllTickets() {
        return supportDeskRepository.findAll();
    }

    public List<SupportDesk> getTicketsByUserId(String userId) {
        return supportDeskRepository.findByUserId(userId);
    }

    public List<SupportDesk> getRecentTickets() {
        return supportDeskRepository.findRecentTickets();
    }

    public SupportDesk getTicketById(String id) {
        return supportDeskRepository.findById(id);
    }

    public SupportDesk createTicket(SupportDesk ticket) {
        supportDeskRepository.save(ticket);
        return ticket;
    }

    public SupportDesk updateTicket(SupportDesk ticket) {
        supportDeskRepository.save(ticket);
        return ticket;
    }

    public void deleteTicket(String id) {
        supportDeskRepository.delete(id);
    }
}
