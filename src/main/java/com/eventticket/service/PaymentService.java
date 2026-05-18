package com.eventticket.service;

import com.eventticket.model.Payment;
import com.eventticket.model.OnlinePayment;
import com.eventticket.model.OfflinePayment;
import com.eventticket.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(String id) {
        return paymentRepository.findById(id);
    }

    public List<Payment> getPaymentsByUser(String email) {
        return paymentRepository.findByUserEmail(email);
    }

    public Payment createPayment(Payment payment) {
        try {
            paymentRepository.save(payment);
        } catch (Exception e) {
            System.err.println("[PaymentService] Error saving payment: " + e.getMessage());
            e.printStackTrace();
        }
        return payment;
    }

    public void deletePayment(String paymentId) {
        try {
            paymentRepository.deleteById(paymentId);
        } catch (Exception e) {
            System.err.println("[PaymentService] Error deleting payment: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Payment updatePaymentStatus(String id, String status) {
        try {
            Payment p = paymentRepository.findById(id);
            if (p != null) {
                p.setPaymentStatus(status);
                paymentRepository.save(p);
                return p;
            }
        } catch (Exception e) {
            System.err.println("[PaymentService] Error updating status: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public Payment processCardPayment(OnlinePayment payment) {
        try {
            payment.processPayment();
            paymentRepository.save(payment);
        } catch (Exception e) {
            System.err.println("[PaymentService] Card payment failed: " + e.getMessage());
            e.printStackTrace();
        }
        return payment;
    }

    public Payment processCashPayment(OfflinePayment payment) {
        try {
            payment.processPayment();
            paymentRepository.save(payment);
        } catch (Exception e) {
            System.err.println("[PaymentService] Cash payment failed: " + e.getMessage());
            e.printStackTrace();
        }
        return payment;
    }

    public Payment refundPayment(String id) {
        try {
            Payment p = paymentRepository.findById(id);
            if (p != null) {
                p.cancelPayment();
                paymentRepository.save(p);
                return p;
            }
        } catch (Exception e) {
            System.err.println("[PaymentService] Refund failed: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
