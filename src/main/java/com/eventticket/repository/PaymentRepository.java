package com.eventticket.repository;

import com.eventticket.model.Payment;
import com.eventticket.model.OnlinePayment;
import com.eventticket.model.OfflinePayment;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository

public class PaymentRepository extends BaseRepository {

    private final String FILE_NAME = "payments.txt";

    public List<Payment> findAll() {
        List<Payment> payments = new ArrayList<>();

        for (String line : readLines(FILE_NAME)) {
            if (line == null || line.trim().isEmpty()) continue;

            String[] parts = line.split("\\|", -1);

            try {

                if (parts.length >= 10) {

                    String paymentId    = parts[0].trim();
                    String userEmail    = parts[1].trim();
                    String eventName    = parts[2].trim();
                    double amount       = Double.parseDouble(parts[3].trim());
                    double discount     = Double.parseDouble(parts[4].trim());
                    double finalAmount  = Double.parseDouble(parts[5].trim());
                    String method       = parts[6].trim();
                    String status       = parts[7].trim();
                    String payDate      = parts[8].trim();
                    String payTime      = parts[9].trim();

                    Payment payment = buildPayment(paymentId, userEmail, eventName,
                                                   amount, discount, finalAmount,
                                                   method, status, payDate, payTime);
                    payments.add(payment);

                } else if (parts.length >= 7) {

                    String paymentId   = parts[0].trim();
                    String userEmail   = parts[1].trim();
                    String eventName   = parts[2].trim();
                    double amount      = Double.parseDouble(parts[3].trim());
                    String method      = parts[4].trim();
                    String status      = parts[5].trim();
                    String dateTime    = parts[6].trim();

                    String payDate = dateTime;
                    String payTime = "";
                    if (dateTime.contains(" ")) {
                        payDate = dateTime.substring(0, dateTime.indexOf(" "));
                        payTime = dateTime.substring(dateTime.indexOf(" ") + 1);
                    }

                    Payment payment = buildPayment(paymentId, userEmail, eventName,
                                                   amount, 0.0, amount,
                                                   method, status, payDate, payTime);
                    payments.add(payment);
                }

            } catch (Exception e) {
                System.err.println("[PaymentRepository] Error parsing line: " + line);
                e.printStackTrace();
            }
        }

        return payments;
    }

    private Payment buildPayment(String paymentId, String userEmail, String eventName,
                                  double amount, double discount, double finalAmount,
                                  String method, String status,
                                  String payDate, String payTime) {
        if ("CARD".equalsIgnoreCase(method)) {
            OnlinePayment op = new OnlinePayment();
            op.setPaymentId(paymentId);
            op.setUserEmail(userEmail);
            op.setEventName(eventName);
            op.setAmount(amount);
            op.setDiscount(discount);
            op.setFinalAmount(finalAmount);
            op.setPaymentMethod("CARD");
            op.setPaymentStatus(status);
            op.setPaymentDate(payDate);
            op.setPaymentTime(payTime);
            return op;
        } else {
            OfflinePayment ofp = new OfflinePayment();
            ofp.setPaymentId(paymentId);
            ofp.setUserEmail(userEmail);
            ofp.setEventName(eventName);
            ofp.setAmount(amount);
            ofp.setDiscount(0.0);
            ofp.setFinalAmount(finalAmount);
            ofp.setPaymentMethod("CASH");
            ofp.setPaymentStatus(status);
            ofp.setPaymentDate(payDate);
            ofp.setPaymentTime(payTime);
            return ofp;
        }
    }

    public Payment findById(String id) {
        return findAll().stream()
                .filter(p -> p.getPaymentId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    public List<Payment> findByUserEmail(String email) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : findAll()) {
            if (p.getUserEmail().equalsIgnoreCase(email)) {
                result.add(p);
            }
        }
        return result;
    }

    public synchronized void save(Payment p) {
        List<Payment> payments = findAll();

        payments.removeIf(existing -> existing.getPaymentId().equalsIgnoreCase(p.getPaymentId()));
        payments.add(p);
        saveAll(payments);
    }

    public synchronized void deleteById(String paymentId) {
        List<Payment> payments = findAll();
        boolean removed = payments.removeIf(p -> p.getPaymentId().equalsIgnoreCase(paymentId));
        if (removed) {
            saveAll(payments);
        }
    }

    public synchronized void cancelPaymentByBookingId(String bookingId) {
        List<Payment> payments = findAll();
        boolean updated = false;

        for (Payment p : payments) {

            if (p.getPaymentId().equalsIgnoreCase("PAY-" + bookingId)
                    || p.getPaymentId().endsWith(bookingId)) {
                p.cancelPayment();
                updated = true;
            }
        }

        if (updated) {
            saveAll(payments);
        }
    }

    private void saveAll(List<Payment> payments) {
        List<String> lines = new ArrayList<>();

        for (Payment p : payments) {
            String line = p.getPaymentId()     + "|" +
                          p.getUserEmail()     + "|" +
                          p.getEventName()     + "|" +
                          p.getAmount()        + "|" +
                          p.getDiscount()      + "|" +
                          p.getFinalAmount()   + "|" +
                          p.getPaymentMethod() + "|" +
                          p.getPaymentStatus() + "|" +
                          p.getPaymentDate()   + "|" +
                          p.getPaymentTime();
            lines.add(line);
        }

        writeLines(FILE_NAME, lines);
    }
}
