package com.eventticket.service;
import com.eventticket.model.Event;
import com.eventticket.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(String id) {
        return eventRepository.findById(id);
    }

    public Event createEvent(Event event) {
        eventRepository.save(event);
        return event;
    }

    public Event updateEvent(Event event) {
        eventRepository.save(event);
        return event;
    }

    public void deleteEvent(String id) {
        eventRepository.delete(id);
    }
}
