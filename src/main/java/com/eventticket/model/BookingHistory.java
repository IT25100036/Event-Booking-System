package com.eventticket.model;

public class BookingHistory {
    private String historyID;
    private String action;
    private String actionDateTime;
    private String status;

    public BookingHistory() {
    }

    public BookingHistory(String historyID, String action, String actionDateTime, String status) {
        this.historyID = historyID;
        this.action = action;
        this.actionDateTime = actionDateTime;
        this.status = status;
    }

    public void displayHistory() {
        System.out.println("--- Booking History ---");
        System.out.println("History ID: " + historyID);
        System.out.println("Action: " + action);
        System.out.println("Date/Time: " + actionDateTime);
        System.out.println("Status: " + status);
    }

    public void saveHistory() {
    }

    public void viewHistory() {
    }

    public String getHistoryID() {
        return historyID;
    }

    public void setHistoryID(String historyID) {
        this.historyID = historyID;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getActionDateTime() {
        return actionDateTime;
    }

    public void setActionDateTime(String actionDateTime) {
        this.actionDateTime = actionDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
