package com.eventticket.model;

public class Seat {
    protected String seatID;
    protected String eventID;
    protected String sessionDate;
    protected String sessionTime;
    protected String seatNumber;
    protected String seatType;
    protected double price;
    protected boolean isAvailable;

    public Seat() {
    }

    public Seat(String seatID, String eventID, String sessionDate, String sessionTime, String seatNumber, String seatType, double price, boolean isAvailable) {
        this.seatID = seatID;
        this.eventID = eventID;
        this.sessionDate = sessionDate;
        this.sessionTime = sessionTime;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public void displaySeat() {
        System.out.println("--- Seat Details ---");
        System.out.println("Seat ID: " + seatID);
        System.out.println("Event ID: " + eventID);
        System.out.println("Session: " + sessionDate + " " + sessionTime);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Type: " + seatType);
        System.out.println("Price: LKR " + price);
        System.out.println("Status: " + (isAvailable ? "Available" : "Booked"));
    }

    public String getSeatID() {
        return seatID;
    }

    public void setSeatID(String seatID) {
        this.seatID = seatID;
    }

    public String getEventID() {
        return eventID;
    }

    public void setEventID(String eventID) {
        this.eventID = eventID;
    }

    public String getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(String sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getSessionTime() {
        return sessionTime;
    }

    public void setSessionTime(String sessionTime) {
        this.sessionTime = sessionTime;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String seatType) {
        this.seatType = seatType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

