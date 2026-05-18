package com.eventticket.model;

public class Admin extends User {
    private String adminRole;

    public Admin() {
        super();
    }

    public Admin(String userID, String name, String email, String password, String phoneNumber, String dateOfBirth, String address, String profileImage, String adminRole) {
        super(userID, name, email, password, phoneNumber, dateOfBirth, address, profileImage);
        this.adminRole = adminRole;
    }

    public void addEvent() {
    }

    public void updateEvent() {
    }

    public void deleteEvent() {
    }

    public void viewEvent() {
    }

    public void manageUsers() {
    }

    public void manageBookings() {
    }

    public void managePayments() {
    }

    public void manageSupportTickets() {
    }

    public void viewReviews() {
    }

    public void deleteReview() {
    }

    public void viewNotifications() {
    }

    public void viewRevenue() {
    }

    public void generateReports() {
    }

    public String getAdminRole() {
        return adminRole;
    }

    public void setAdminRole(String adminRole) {
        this.adminRole = adminRole;
    }
}
