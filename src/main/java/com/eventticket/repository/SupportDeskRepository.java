package com.eventticket.repository;
import com.eventticket.model.SupportDesk;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class SupportDeskRepository extends BaseRepository {
    private final String FILE_NAME_1 = "support.txt";
    private final String FILE_NAME_2 = "supporttickets.txt";

    public List<SupportDesk> findAll() {
        List<SupportDesk> tickets = new ArrayList<>();
        // We can just read from one file to avoid duplicates, assuming both are kept in sync
        try {
            for (String line : readLines(FILE_NAME_1)) {
                if (line == null || line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|", -1);

                if (parts.length >= 16) {
                    tickets.add(new SupportDesk(
                        parts[0].trim(),  // ticketId
                        parts[1].trim(),  // category
                        parts[2].trim(),  // fullName
                        parts[3].trim(),  // email
                        parts[4].trim(),  // transactionId
                        parts[5].trim(),  // bankName
                        parts[6].trim(),  // currentSeat
                        parts[7].trim(),  // preferredSeat
                        parts[8].trim(),  // bookingId
                        parts[9].trim(),  // refundReason
                        parts[10].trim(), // accountEmailOrUsername
                        parts[11].trim(), // subject
                        parts[12].trim(), // description
                        parts[13].trim(), // screenshotPath
                        parts[14].trim(), // status
                        parts[15].trim()  // createdDate
                    ));
                } else if (parts.length >= 10) {
                    // Fallback for legacy format (ticketId|userName|email|bookingId|category|subject|description|screenshotPath|status|createdDate + optional bankName, txn)
                    // This fallback maps older fields correctly based on previous implementations to prevent crashes on legacy records.
                    String tId = parts[0].trim();
                    String uName = parts[1].trim();
                    String eml = parts[2].trim();
                    String bId = parts[3].trim();
                    String cat = parts[4].trim();
                    String sub = parts[5].trim();
                    String desc = parts[6].trim();
                    String path = parts[7].trim();
                    String st = parts[8].trim();
                    String date = parts[9].trim();
                    String bank = parts.length >= 12 ? parts[10].trim() : "";
                    String txn = parts.length >= 12 ? parts[11].trim() : "";

                    tickets.add(new SupportDesk(
                        tId, cat, uName, eml, txn, bank, "", "", bId, "", "", sub, desc, path, st, date
                    ));
                } else if (parts.length >= 9) {
                     // Older 9-field fallback
                     tickets.add(new SupportDesk(
                        parts[0].trim(), parts[4].trim(), parts[1].trim(), parts[2].trim(),
                        "", "", "", "", parts[3].trim(), "", "", parts[5].trim(), parts[6].trim(),
                        "", parts[7].trim(), parts[8].trim()
                    ));
                }
            }
        } catch (Exception e) {
            System.err.println("[SupportDeskRepository] Error reading support tickets: " + e.getMessage());
            e.printStackTrace();
        }
        return tickets;
    }

    public List<SupportDesk> findByUserId(String userId) {
        List<SupportDesk> res = new ArrayList<>();
        for (SupportDesk t : findAll()) {
            if (t.getEmail().trim().equalsIgnoreCase(userId.trim()) ||
                t.getTicketId().trim().startsWith(userId.trim())) {
                res.add(t);
            }
        }
        return res;
    }

    public List<SupportDesk> findRecentTickets() {
        return findAll();
    }

    public SupportDesk findById(String id) {
        return findAll().stream()
                .filter(t -> t.getTicketId().trim().equalsIgnoreCase(id.trim()))
                .findFirst()
                .orElse(null);
    }

    public void save(SupportDesk t) {
        try {
            List<SupportDesk> tickets = findAll();
            tickets.removeIf(tk -> tk.getTicketId().trim().equalsIgnoreCase(t.getTicketId().trim()));
            tickets.add(t);
            saveAll(tickets);
        } catch (Exception e) {
            System.err.println("[SupportDeskRepository] Error saving support ticket: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void delete(String id) {
        try {
            List<SupportDesk> tickets = findAll();
            tickets.removeIf(t -> t.getTicketId().trim().equalsIgnoreCase(id.trim()));
            saveAll(tickets);
        } catch (Exception e) {
            System.err.println("[SupportDeskRepository] Error deleting support ticket: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void saveAll(List<SupportDesk> tickets) {
        try {
            List<String> lines = new ArrayList<>();
            for (SupportDesk t : tickets) {
                // Exact 16-field format
                String line = t.getTicketId()                 + "|" +
                              t.getCategory()                 + "|" +
                              t.getFullName()                 + "|" +
                              t.getEmail()                    + "|" +
                              t.getTransactionId()            + "|" +
                              t.getBankName()                 + "|" +
                              t.getCurrentSeat()              + "|" +
                              t.getPreferredSeat()            + "|" +
                              t.getBookingId()                + "|" +
                              t.getRefundReason()             + "|" +
                              t.getAccountEmailOrUsername()   + "|" +
                              t.getSubject()                  + "|" +
                              t.getDescription()              + "|" +
                              t.getScreenshotPath()           + "|" +
                              t.getStatus()                   + "|" +
                              t.getCreatedDate();
                lines.add(line);
            }
            writeLines(FILE_NAME_1, lines);
            writeLines(FILE_NAME_2, lines);
        } catch (Exception e) {
            System.err.println("[SupportDeskRepository] Error serializing support tickets: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
