package com.eventticket.model;

public class OfflinePayment extends Payment {

    private String paymentLocation;

    public OfflinePayment() {
        setPaymentMethod("CASH");
    }

    public OfflinePayment(String paymentId, String userEmail, String eventName,
                          double amount, String paymentDate, String paymentTime,
                          String paymentLocation) {

        super(paymentId, userEmail, eventName,
              amount, 0.0, amount,
              "CASH", "PENDING",
              paymentDate, paymentTime);

        this.paymentLocation = paymentLocation;
    }

    @Override
    public void processPayment() {
        try {

            setDiscount(0.0);
            setFinalAmount(getAmount());

            setPaymentStatus("PENDING");

            System.out.println("Offline (cash) payment registered successfully.");
            System.out.println("Customer must pay LKR " + getFinalAmount() + " at " + paymentLocation);
            viewPayment();

        } catch (Exception e) {
            System.err.println("Offline payment registration failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public String getPaymentLocation() {
        return paymentLocation;
    }

    public void   setPaymentLocation(String loc) {
        this.paymentLocation = loc;
    }
}
