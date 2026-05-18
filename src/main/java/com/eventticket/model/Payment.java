package com.eventticket.model;

public abstract class Payment {

    private String paymentId;
    private String userEmail;
    private String eventName;
    private double amount;
    private double discount;
    private double finalAmount;
    private String paymentMethod;
    private String paymentStatus;
    private String paymentDate;
    private String paymentTime;

    public Payment() {
    }

    public Payment(String paymentId, String userEmail, String eventName,
                   double amount, double discount, double finalAmount,
                   String paymentMethod, String paymentStatus,
                   String paymentDate, String paymentTime) {
        this.paymentId     = paymentId;
        this.userEmail     = userEmail;
        this.eventName     = eventName;
        this.amount        = amount;
        this.discount      = discount;
        this.finalAmount   = finalAmount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.paymentDate   = paymentDate;
        this.paymentTime   = paymentTime;
    }

    public abstract void processPayment();

    public void calculateAmount() {
        if (this.discount > 0) {
            this.finalAmount = this.amount - (this.amount * this.discount / 100.0);
        } else {
            this.finalAmount = this.amount;
        }
    }

    public void viewPayment() {
        System.out.println("====== Payment Summary ======");
        System.out.println("Payment ID    : " + paymentId);
        System.out.println("User Email    : " + userEmail);
        System.out.println("Event         : " + eventName);
        System.out.println("Amount        : LKR " + amount);
        System.out.println("Discount      : " + discount + "%");
        System.out.println("Final Amount  : LKR " + finalAmount);
        System.out.println("Method        : " + paymentMethod);
        System.out.println("Status        : " + paymentStatus);
        System.out.println("Date          : " + paymentDate);
        System.out.println("Time          : " + paymentTime);
        System.out.println("=============================");
    }

    public void cancelPayment() {
        this.paymentStatus = "CANCELLED";
        System.out.println("Payment " + paymentId + " has been cancelled.");
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void   setPaymentId(String id) {
        this.paymentId = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void   setUserEmail(String email) {
        this.userEmail = email;
    }

    public String getEventName() {
        return eventName;
    }

    public void   setEventName(String name) {
        this.eventName = name;
    }

    public double getAmount() {
        return amount;
    }

    public void   setAmount(double amount) {
        this.amount = amount;
    }

    public double getDiscount() {
        return discount;
    }

    public void   setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void   setFinalAmount(double amount) {
        this.finalAmount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void   setPaymentMethod(String method) {
        this.paymentMethod = method;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void   setPaymentStatus(String status) {
        this.paymentStatus = status;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void   setPaymentDate(String date) {
        this.paymentDate = date;
    }

    public String getPaymentTime() {
        return paymentTime;
    }

    public void   setPaymentTime(String time) {
        this.paymentTime = time;
    }

    public String getPaymentID() {
        return paymentId;
    }

    public void   setPaymentID(String id) {
        this.paymentId = id;
    }

    public String getStatus() {
        return paymentStatus;
    }

    public void   setStatus(String status) {
        this.paymentStatus = status;
    }

    public String getDateTime() {
        if (paymentDate != null && paymentTime != null) {
            return paymentDate + " " + paymentTime;
        }
        return paymentDate != null ? paymentDate : "";
    }

    public void setDateTime(String dateTime) {
        if (dateTime != null && dateTime.contains(" ")) {
            int spaceIdx = dateTime.indexOf(" ");
            this.paymentDate = dateTime.substring(0, spaceIdx);
            this.paymentTime = dateTime.substring(spaceIdx + 1);
        } else {
            this.paymentDate = dateTime;
            this.paymentTime = "";
        }
    }
}
