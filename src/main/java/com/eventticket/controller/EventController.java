package com.eventticket.controller;
import com.eventticket.model.Event;
import com.eventticket.service.EventService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "http://localhost:3000")

public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping

    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")

    public Event getEvent(@PathVariable String id) {
        return eventService.getEventById(id);
    }

    @PostMapping

    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    @PutMapping("/{id}")

    public Event updateEvent(@PathVariable String id, @RequestBody Event event) {
        event.setEventID(id);
        return eventService.updateEvent(event);
    }

    @DeleteMapping("/{id}")

    public void deleteEvent(@PathVariable String id) {
        eventService.deleteEvent(id);
    }
}
