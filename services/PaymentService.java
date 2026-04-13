package services;

import models.Payment;
import enums.PaymentStatus;

public class PaymentService {
    public boolean processPayment(Payment payment) {
        return payment.processPayment(payment.getAmount());
    }

    public PaymentStatus getPaymentStatus(String paymentId) {
        // In real implementation, fetch from database
        return PaymentStatus.SUCCESS; // Mock
    }
}