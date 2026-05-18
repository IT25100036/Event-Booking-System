package com.eventticket.controller;
import com.eventticket.model.SupportDesk;
import com.eventticket.service.SupportDeskService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@RestController
@RequestMapping("/api/support")
@CrossOrigin(origins = "http://localhost:3000")

public class SupportDeskController {
    private final SupportDeskService supportDeskService;

    public SupportDeskController(SupportDeskService supportDeskService) {
        this.supportDeskService = supportDeskService;
    }

    @GetMapping

    public List<SupportDesk> getAllTickets() {
        return supportDeskService.getAllTickets();
    }

    @GetMapping("/recent")

    public List<SupportDesk> getRecentTickets() {
        return supportDeskService.getRecentTickets();
    }

    @GetMapping("/user/{email}")

    public List<SupportDesk> getUserTickets(@PathVariable String email) {
        return supportDeskService.getTicketsByUserId(email);
    }

    @GetMapping("/{ticketId}")

    public SupportDesk getTicketById(@PathVariable String ticketId) {
        return supportDeskService.getTicketById(ticketId);
    }

    @PostMapping(value = "/create", consumes = "multipart/form-data")
    public SupportDesk createTicketMultipart(
            @RequestParam("ticketId") String ticketId,
            @RequestParam("category") String category,
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam(value = "transactionId", defaultValue = "") String transactionId,
            @RequestParam(value = "bankName", defaultValue = "") String bankName,
            @RequestParam(value = "currentSeat", defaultValue = "") String currentSeat,
            @RequestParam(value = "preferredSeat", defaultValue = "") String preferredSeat,
            @RequestParam(value = "bookingId", defaultValue = "") String bookingId,
            @RequestParam(value = "refundReason", defaultValue = "") String refundReason,
            @RequestParam(value = "accountEmailOrUsername", defaultValue = "") String accountEmailOrUsername,
            @RequestParam("subject") String subject,
            @RequestParam("description") String description,
            @RequestParam("status") String status,
            @RequestParam("createdDate") String createdDate,

            @RequestParam(value = "screenshot", required = false) MultipartFile screenshot) {

        String screenshotPath = "";

        if (screenshot != null && !screenshot.isEmpty()) {
            try {
                String uploadDir = "uploads";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String originalName = screenshot.getOriginalFilename();
                String safeFileName = ticketId + "_" + (originalName != null ? originalName : "receipt.png");
                Path targetPath = Paths.get(uploadDir, safeFileName);
                Files.copy(screenshot.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
                screenshotPath = uploadDir + "/" + safeFileName;
            } catch (Exception e) {
                System.err.println("[SupportDeskController] File upload failed: " + e.getMessage());
            }
        }

        StringBuilder extendedDescription = new StringBuilder(description);
        if (!transactionId.isEmpty()) extendedDescription.append(" | TxnID: ").append(transactionId);
        if (!bankName.isEmpty()) extendedDescription.append(" | Bank: ").append(bankName);
        if (!currentSeat.isEmpty()) extendedDescription.append(" | CurrentSeat: ").append(currentSeat);
        if (!preferredSeat.isEmpty()) extendedDescription.append(" | PreferredSeat: ").append(preferredSeat);
        if (!bookingId.isEmpty()) extendedDescription.append(" | BookingID: ").append(bookingId);
        if (!refundReason.isEmpty()) extendedDescription.append(" | RefundReason: ").append(refundReason);
        if (!accountEmailOrUsername.isEmpty()) extendedDescription.append(" | Account: ").append(accountEmailOrUsername);

        SupportDesk ticket = new SupportDesk(
            ticketId, category, fullName, email, "", "",
            "", "", "", "",
            "", subject, extendedDescription.toString(), screenshotPath, "PENDING", createdDate
        );

        return supportDeskService.createTicket(ticket);
    }

    @PostMapping(value = "/create", consumes = "application/json")

    public SupportDesk createTicketJson(@RequestBody SupportDesk ticket) {
        if (ticket.getScreenshotPath() == null) {
            ticket.setScreenshotPath("");
        }
        return supportDeskService.createTicket(ticket);
    }

    @PutMapping(value = "/update/{ticketId}", consumes = "multipart/form-data")
    public SupportDesk updateTicketMultipart(
            @PathVariable("ticketId") String ticketId,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam(value = "fullName", required = false) String fullName,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "transactionId", required = false) String transactionId,
            @RequestParam(value = "bankName", required = false) String bankName,
            @RequestParam(value = "currentSeat", required = false) String currentSeat,
            @RequestParam(value = "preferredSeat", required = false) String preferredSeat,
            @RequestParam(value = "bookingId", required = false) String bookingId,
            @RequestParam(value = "refundReason", required = false) String refundReason,
            @RequestParam(value = "accountEmailOrUsername", required = false) String accountEmailOrUsername,
            @RequestParam(value = "subject", required = false) String subject,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "status", required = false) String status,

            @RequestParam(value = "screenshot", required = false) MultipartFile screenshot) {

        SupportDesk existing = supportDeskService.getTicketById(ticketId);
        if (existing == null) {
            throw new RuntimeException("Ticket not found: " + ticketId);
        }

        if (fullName != null && fullName.trim().isEmpty()) throw new IllegalArgumentException("Full Name cannot be empty");
        if (subject != null && subject.trim().isEmpty()) throw new IllegalArgumentException("Subject cannot be empty");
        if (description != null && description.trim().isEmpty()) throw new IllegalArgumentException("Description cannot be empty");

        if (category != null) existing.setCategory(category);
        if (fullName != null) existing.setFullName(fullName);
        if (email != null) existing.setEmail(email);
        if (transactionId != null) existing.setTransactionId(transactionId);
        if (bankName != null) existing.setBankName(bankName);
        if (currentSeat != null) existing.setCurrentSeat(currentSeat);
        if (preferredSeat != null) existing.setPreferredSeat(preferredSeat);
        if (bookingId != null) existing.setBookingId(bookingId);
        if (refundReason != null) existing.setRefundReason(refundReason);
        if (accountEmailOrUsername != null) existing.setAccountEmailOrUsername(accountEmailOrUsername);
        if (subject != null) existing.setSubject(subject);
        if (description != null) existing.setDescription(description);
        if (status != null) existing.setStatus(status);

        if (screenshot != null && !screenshot.isEmpty()) {
            try {
                String uploadDir = "uploads";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();
                String originalName = screenshot.getOriginalFilename();
                String safeFileName = ticketId + "_edit_" + (originalName != null ? originalName : "receipt.png");
                Path targetPath = Paths.get(uploadDir, safeFileName);
                Files.copy(screenshot.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
                existing.setScreenshotPath(uploadDir + "/" + safeFileName);
            } catch (Exception e) {
                System.err.println("[SupportDeskController] File upload failed during update: " + e.getMessage());
            }
        }

        return supportDeskService.updateTicket(existing);
    }

    @PutMapping(value = "/update/{ticketId}", consumes = "application/json")
    public SupportDesk updateTicketJson(
            @PathVariable("ticketId") String ticketId,

            @RequestBody SupportDesk updatedTicket) {

        SupportDesk existing = supportDeskService.getTicketById(ticketId);
        if (existing == null) {
            throw new RuntimeException("Ticket not found: " + ticketId);
        }

        if (updatedTicket.getCategory() != null) existing.setCategory(updatedTicket.getCategory());
        if (updatedTicket.getFullName() != null) existing.setFullName(updatedTicket.getFullName());
        if (updatedTicket.getTransactionId() != null) existing.setTransactionId(updatedTicket.getTransactionId());
        if (updatedTicket.getBankName() != null) existing.setBankName(updatedTicket.getBankName());
        if (updatedTicket.getCurrentSeat() != null) existing.setCurrentSeat(updatedTicket.getCurrentSeat());
        if (updatedTicket.getPreferredSeat() != null) existing.setPreferredSeat(updatedTicket.getPreferredSeat());
        if (updatedTicket.getBookingId() != null) existing.setBookingId(updatedTicket.getBookingId());
        if (updatedTicket.getRefundReason() != null) existing.setRefundReason(updatedTicket.getRefundReason());
        if (updatedTicket.getAccountEmailOrUsername() != null) existing.setAccountEmailOrUsername(updatedTicket.getAccountEmailOrUsername());
        if (updatedTicket.getSubject() != null) existing.setSubject(updatedTicket.getSubject());
        if (updatedTicket.getDescription() != null) existing.setDescription(updatedTicket.getDescription());
        if (updatedTicket.getStatus() != null) existing.setStatus(updatedTicket.getStatus());
        if (updatedTicket.getScreenshotPath() != null && !updatedTicket.getScreenshotPath().isEmpty()) {
            existing.setScreenshotPath(updatedTicket.getScreenshotPath());
        }

        return supportDeskService.updateTicket(existing);
    }

    @DeleteMapping("/delete/{ticketId}")

    public void deleteTicket(@PathVariable String ticketId) {
        supportDeskService.deleteTicket(ticketId);
    }
}
