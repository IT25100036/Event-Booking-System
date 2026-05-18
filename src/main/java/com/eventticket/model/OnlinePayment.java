package com.eventticket.model;

public class OnlinePayment extends Payment implements Discountable {

    private String cardHolderName;
    private String cardNumber;
    private String expiryDate;
    private String cvv;

    public OnlinePayment() {
        setPaymentMethod("CARD");
    }

    public OnlinePayment(String paymentId, String userEmail, String eventName,
                         double amount, double discount, double finalAmount,
                         String paymentStatus, String paymentDate, String paymentTime,
                         String cardHolderName, String cardNumber,
                         String expiryDate, String cvv) {

        super(paymentId, userEmail, eventName,
              amount, discount, finalAmount,
              "CARD", paymentStatus, paymentDate, paymentTime);

        this.cardHolderName = cardHolderName;
        this.cardNumber     = cardNumber;
        this.expiryDate     = expiryDate;
        this.cvv            = cvv;
    }

    @Override
    public void processPayment() {
        try {

            calculateAmount();

            setPaymentStatus("SUCCESS");

            System.out.println("Online payment processed successfully.");
            System.out.println("Final amount charged: LKR " + getFinalAmount());
            viewPayment();

        } catch (Exception e) {
            setPaymentStatus("FAILED");
            System.err.println("Online payment processing failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public double applyDiscount(int numberOfSeats) {
        if (numberOfSeats >= 2) {
            setDiscount(10.0);
            setFinalAmount(getAmount() * 0.90);
            System.out.println("10% discount applied for " + numberOfSeats + " seats.");
        } else {
            setDiscount(0.0);
            setFinalAmount(getAmount());
            System.out.println("No discount applied (less than 2 seats).");
        }
        return getFinalAmount();
    }

    public void refundPayment() {
        cancelPayment();
        System.out.println("Refund initiated for card payment: " + getPaymentId());
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void   setCardHolderName(String name) {
        this.cardHolderName = name;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void   setCardNumber(String number) {
        this.cardNumber = number;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void   setExpiryDate(String date) {
        this.expiryDate = date;
    }

    public String getCvv() {
        return cvv;
    }

    public void   setCvv(String cvv) {
        this.cvv = cvv;
    }
}
