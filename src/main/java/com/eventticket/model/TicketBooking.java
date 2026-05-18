package com.eventticket.model;

public class TicketBooking {
    private String bookingID;
    private String userID;
    private String eventID;
    private String eventName;
    private String sessionDate;
    private String sessionTime;
    private String seatNumbers;
    private int numberOfSeats;
    private double totalAmount;
    private String paymentMethod;
    private String paymentStatus;
    private String bookingStatus;
    private String bookingDateTime;

    private BookingHistory history;

    private Event event;

    private Payment payment;

    public TicketBooking() {
        this.history = new BookingHistory("H-001", "Initial", "Now", "Pending");
    }

    public TicketBooking(String bookingID, String userID, String eventID, String eventName, String sessionDate, String sessionTime,
                         String seatNumbers, int numberOfSeats, double totalAmount, String paymentMethod,
                         String paymentStatus, String bookingStatus, String bookingDateTime) {
        this.bookingID = bookingID;
        this.userID = userID;
        this.eventID = eventID;
        this.eventName = eventName;
        this.sessionDate = sessionDate;
        this.sessionTime = sessionTime;
        this.seatNumbers = seatNumbers;
        this.numberOfSeats = numberOfSeats;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.bookingStatus = bookingStatus;
        this.bookingDateTime = bookingDateTime;

        this.history = new BookingHistory(bookingID + "_H1", "Booking Confirmed", bookingDateTime, bookingStatus);
    }

    public TicketBooking(String bookingID, String seatNumbers, int numberOfSeats, String bookingDateTime, String bookingStatus, double totalAmount) {
        this(bookingID, "", "", "", "", "", seatNumbers, numberOfSeats, totalAmount, "", "", bookingStatus, bookingDateTime);
    }

    public void displayBooking() {
        System.out.println("--- Ticket Booking Details ---");
        System.out.println("Booking ID: " + bookingID);
        System.out.println("Event: " + eventName);
        System.out.println("User ID: " + userID);
        System.out.println("Seat Numbers: " + seatNumbers);
        System.out.println("Total Amount: $" + totalAmount);

        if (event != null) {
            event.displayEvent();
        }

        if (payment != null) {
            payment.viewPayment();
        }

        if (history != null) {
            history.displayHistory();
        }
    }

    public void createBooking() {
    }

    public void updateBooking() {
    }

    public void cancelBooking() {
    }

    public void viewBooking() {
    }

    public String getBookingID() {
        return bookingID;
    }

    public void setBookingID(String bookingID) {
        this.bookingID = bookingID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getEventID() {
        return eventID;
    }

    public void setEventID(String eventID) {
        this.eventID = eventID;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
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

    public String getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(String seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public String getBookingDateTime() {
        return bookingDateTime;
    }

    public void setBookingDateTime(String bookingDateTime) {
        this.bookingDateTime = bookingDateTime;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public BookingHistory getHistory() {
        return history;
    }

    public void setHistory(BookingHistory history) {
        this.history = history;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

}
