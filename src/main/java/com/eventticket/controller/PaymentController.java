package com.eventticket.controller;

import com.eventticket.model.Payment;
import com.eventticket.model.OnlinePayment;
import com.eventticket.model.OfflinePayment;
import com.eventticket.service.PaymentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")

public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping

    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/user/{email}")

    public List<Payment> getPaymentsByUser(@PathVariable String email) {
        return paymentService.getPaymentsByUser(email);
    }

    @GetMapping("/{id}")

    public Payment getPayment(@PathVariable String id) {
        return paymentService.getPaymentById(id);
    }

    @PostMapping("/card")

    public Payment processCard(@RequestBody OnlinePayment payment) {
        return paymentService.processCardPayment(payment);
    }

    @PostMapping("/cash")

    public Payment processCash(@RequestBody OfflinePayment payment) {
        return paymentService.processCashPayment(payment);
    }

    @DeleteMapping("/{paymentId}")

    public void deletePayment(@PathVariable String paymentId) {
        paymentService.deletePayment(paymentId);
    }

    @PutMapping("/{paymentId}/status")
    public Payment updateStatus(@PathVariable String paymentId,

                                @RequestParam String status) {
        return paymentService.updatePaymentStatus(paymentId, status);
    }

    @PutMapping("/{id}/refund")

    public Payment refundPayment(@PathVariable String id) {
        return paymentService.refundPayment(id);
    }

    @PostMapping

    public Payment createPayment(@RequestBody OnlinePayment payment) {

        return paymentService.processCardPayment(payment);
    }
}
