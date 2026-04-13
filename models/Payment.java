package models;

import enums.PaymentStatus;

public class Payment {
    String paymentId;
    double amount;
    PaymentStatus status;

    public Payment(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public boolean processPayment(double amount) {
        // Simulate payment processing
        if (amount > 0) {
            this.status = PaymentStatus.SUCCESS;
            return true;
        } else {
            this.status = PaymentStatus.FAILED;
            return false;
        }
    }

    // Getters
    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public PaymentStatus getStatus() { return status; }
}
