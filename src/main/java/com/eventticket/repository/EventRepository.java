package com.eventticket.repository;
import com.eventticket.model.Event;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class EventRepository extends BaseRepository {
    private final String FILE_NAME = "events.txt";

    public List<Event> findAll() {
        List<Event> events = new ArrayList<>();
        for (String line : readLines(FILE_NAME)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 11) {
                events.add(new Event(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    parts[5],
                    Double.parseDouble(parts[6]),
                    Integer.parseInt(parts[7]),
                    Integer.parseInt(parts[8]),
                    parts[9],
                    parts[10]
                ));
            }
        }
        return events;
    }

    public Event findById(String id) {
        return findAll().stream().filter(e -> e.getEventID().equals(id)).findFirst().orElse(null);
    }

    public void save(Event event) {
        List<Event> events = findAll();
        events.removeIf(e -> e.getEventID().equals(event.getEventID()));
        events.add(event);
        saveAll(events);
    }

    public void delete(String id) {
        List<Event> events = findAll();
        events.removeIf(e -> e.getEventID().equals(id));
        saveAll(events);
    }

    private void saveAll(List<Event> events) {
        List<String> lines = new ArrayList<>();
        for (Event e : events) {
            lines.add(e.getEventID() + "|" + e.getTitle() + "|" + e.getCategory() + "|" + e.getDate() + "|" + e.getTime() + "|" + e.getLocation() + "|" + e.getPrice() + "|" + e.getTotalSeats() + "|" + e.getAvailableSeats() + "|" + e.getImage() + "|" + e.getDescription());
        }
        writeLines(FILE_NAME, lines);
    }
}
