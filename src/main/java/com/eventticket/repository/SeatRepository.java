package com.eventticket.repository;
import com.eventticket.model.Seat;
import com.eventticket.model.RegularSeat;
import com.eventticket.model.VIPSeat;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class SeatRepository extends BaseRepository {
    private final String FILE_NAME = "seats.txt";

    public List<Seat> findAll() {
        List<Seat> seats = new ArrayList<>();
        for (String line : readLines(FILE_NAME)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 8) {

                String seatID = parts[0];
                String eventID = parts[1];
                String sessionDate = parts[2];
                String sessionTime = parts[3];
                String seatNumber = parts[4];
                String seatType = parts[5];
                double price = Double.parseDouble(parts[6]);
                boolean isAvailable = Boolean.parseBoolean(parts[7]);

                if ("VIP".equalsIgnoreCase(seatType)) {
                    String benefits = parts.length > 8 ? parts[8] : "Priority Access";
                    seats.add(new VIPSeat(seatID, eventID, sessionDate, sessionTime, seatNumber, price, isAvailable, benefits));
                } else {
                    seats.add(new RegularSeat(seatID, eventID, sessionDate, sessionTime, seatNumber, price, isAvailable));
                }
            }
        }
        return seats;
    }

    public List<Seat> findByEventAndSession(String eventId, String sessionDate, String sessionTime) {
        List<Seat> all = findAll();
        List<Seat> result = new ArrayList<>();
        for (Seat s : all) {
            if (s.getEventID().equals(eventId) &&
                s.getSessionDate().equals(sessionDate) &&
                s.getSessionTime().equalsIgnoreCase(sessionTime)) {
                result.add(s);
            }
        }

        if (result.size() < 72) {
            System.out.println("[BACKEND] Generating missing seats for Event: " + eventId + " Session: " + sessionDate + " " + sessionTime);
            String[] rows = {"A", "B", "C", "D", "E", "F"};

            Map<String, Seat> existingSeatMap = new HashMap<>();
            for (Seat s : result) {
                existingSeatMap.put(s.getSeatNumber(), s);
            }

            List<Seat> fullGrid = new ArrayList<>();
            boolean updated = false;

            for (String row : rows) {
                for (int i = 1; i <= 12; i++) {
                    String seatNum = row + i;
                    if (existingSeatMap.containsKey(seatNum)) {
                        fullGrid.add(existingSeatMap.get(seatNum));
                    } else {
                        String seatID = "S-" + eventId + "-" + sessionDate.replace("-","") + "-" + seatNum;
                        String type = (row.equals("A") || row.equals("B")) ? "VIP" : "REGULAR";
                        double price = type.equals("VIP") ? 4500 : 3000;

                        Seat s;
                        if (type.equals("VIP")) {
                            s = new VIPSeat(seatID, eventId, sessionDate, sessionTime, seatNum, price, true, "Priority Access");
                        } else {
                            s = new RegularSeat(seatID, eventId, sessionDate, sessionTime, seatNum, price, true);
                        }
                        all.add(s);
                        fullGrid.add(s);
                        updated = true;
                    }
                }
            }

            if (updated) {
                saveAll(all);
            }
            return fullGrid;
        }
        return result;
    }

    public void bookSeats(String eventId, String sessionDate, String sessionTime, List<String> seatNumbers) {
        List<Seat> allSeats = findAll();
        Set<String> processedNumbers = new HashSet<>();
        boolean updated = false;

        for (Seat s : allSeats) {
            if (s.getEventID().equals(eventId) &&
                s.getSessionDate().equals(sessionDate) &&
                s.getSessionTime().equalsIgnoreCase(sessionTime) &&
                seatNumbers.contains(s.getSeatNumber())) {
                s.setAvailable(false);
                processedNumbers.add(s.getSeatNumber());
                updated = true;
            }
        }

        for (String seatNum : seatNumbers) {
            if (!processedNumbers.contains(seatNum)) {
                String seatID = "S-" + eventId + "-" + System.currentTimeMillis() + "-" + seatNum;
                String type = seatNum.startsWith("A") || seatNum.startsWith("B") ? "VIP" : "REGULAR";
                double price = type.equals("VIP") ? 4500 : 3000;

                Seat newSeat;
                if (type.equals("VIP")) {
                    newSeat = new VIPSeat(seatID, eventId, sessionDate, sessionTime, seatNum, price, false, "Priority Access");
                } else {
                    newSeat = new RegularSeat(seatID, eventId, sessionDate, sessionTime, seatNum, price, false);
                }
                allSeats.add(newSeat);
                updated = true;
            }
        }

        if (updated) {
            saveAll(allSeats);
        }
    }

    public void cancelSeats(String eventId, String sessionDate, String sessionTime, List<String> seatNumbers) {
        List<Seat> allSeats = findAll();
        boolean updated = false;

        for (Seat s : allSeats) {
            if (s.getEventID().equals(eventId) &&
                s.getSessionDate().equals(sessionDate) &&
                s.getSessionTime().equalsIgnoreCase(sessionTime) &&
                seatNumbers.contains(s.getSeatNumber())) {
                s.setAvailable(true);
                updated = true;
            }
        }

        if (updated) {
            saveAll(allSeats);
        }
    }

    public Seat findById(String id) {
        return findAll().stream().filter(s -> s.getSeatID().equals(id)).findFirst().orElse(null);
    }

    public void save(Seat seat) {
        List<Seat> seats = findAll();
        seats.removeIf(s -> s.getSeatID().equals(seat.getSeatID()));
        seats.add(seat);
        saveAll(seats);
    }

    private void saveAll(List<Seat> seats) {
        List<String> lines = new ArrayList<>();
        for (Seat s : seats) {
            StringBuilder sb = new StringBuilder();
            sb.append(s.getSeatID()).append("|")
              .append(s.getEventID()).append("|")
              .append(s.getSessionDate()).append("|")
              .append(s.getSessionTime()).append("|")
              .append(s.getSeatNumber()).append("|")
              .append(s.getSeatType()).append("|")
              .append(s.getPrice()).append("|")
              .append(s.isAvailable());

            if (s instanceof VIPSeat) {
                sb.append("|").append(((VIPSeat)s).getVipBenefits());
            }
            lines.add(sb.toString());
        }
        writeLines(FILE_NAME, lines);
    }
}

