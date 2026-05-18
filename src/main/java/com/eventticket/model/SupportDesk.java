package com.eventticket.model;

public class SupportDesk {
    private String ticketId;
    private String category;
    private String fullName;
    private String email;
    private String transactionId;
    private String bankName;
    private String currentSeat;
    private String preferredSeat;
    private String bookingId;
    private String refundReason;
    private String accountEmailOrUsername;
    private String subject;
    private String description;
    private String screenshotPath;
    private String status;
    private String createdDate;

    public SupportDesk() {
    }

    public SupportDesk(String ticketId, String category, String fullName, String email,
                       String transactionId, String bankName, String currentSeat,
                       String preferredSeat, String bookingId, String refundReason,
                       String accountEmailOrUsername, String subject, String description,
                       String screenshotPath, String status, String createdDate) {
        this.ticketId = ticketId;
        this.category = category;
        this.fullName = fullName;
        this.email = email;
        this.transactionId = transactionId;
        this.bankName = bankName;
        this.currentSeat = currentSeat;
        this.preferredSeat = preferredSeat;
        this.bookingId = bookingId;
        this.refundReason = refundReason;
        this.accountEmailOrUsername = accountEmailOrUsername;
        this.subject = subject;
        this.description = description;
        this.screenshotPath = screenshotPath;
        this.status = status;
        this.createdDate = createdDate;
    }

    public String getTicketId() {
        return ticketId != null ? ticketId : "";
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getCategory() {
        return category != null ? category : "";
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFullName() {
        return fullName != null ? fullName : "";
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email != null ? email : "";
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTransactionId() {
        return transactionId != null ? transactionId : "";
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getBankName() {
        return bankName != null ? bankName : "";
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getCurrentSeat() {
        return currentSeat != null ? currentSeat : "";
    }

    public void setCurrentSeat(String currentSeat) {
        this.currentSeat = currentSeat;
    }

    public String getPreferredSeat() {
        return preferredSeat != null ? preferredSeat : "";
    }

    public void setPreferredSeat(String preferredSeat) {
        this.preferredSeat = preferredSeat;
    }

    public String getBookingId() {
        return bookingId != null ? bookingId : "";
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getRefundReason() {
        return refundReason != null ? refundReason : "";
    }

    public void setRefundReason(String refundReason) {
        this.refundReason = refundReason;
    }

    public String getAccountEmailOrUsername() {
        return accountEmailOrUsername != null ? accountEmailOrUsername : "";
    }

    public void setAccountEmailOrUsername(String accountEmailOrUsername) {
        this.accountEmailOrUsername = accountEmailOrUsername;
    }

    public String getSubject() {
        return subject != null ? subject : "";
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description != null ? description : "";
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getScreenshotPath() {
        return screenshotPath != null ? screenshotPath : "";
    }

    public void setScreenshotPath(String screenshotPath) {
        this.screenshotPath = screenshotPath;
    }

    public String getStatus() {
        return status != null ? status : "";
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreatedDate() {
        return createdDate != null ? createdDate : "";
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public void displaySupport() {
        System.out.println("--- Support Ticket Details ---");
        System.out.println("Ticket ID: " + getTicketId());
        System.out.println("Category: " + getCategory());
        System.out.println("Subject: " + getSubject());
        System.out.println("Status: " + getStatus());
    }
}
