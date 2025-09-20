package com.learn2code.dependencyinversion;

public class PaymentManager {
    private final IPaymentMethod paymentMethod;

    public PaymentManager(IPaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment() {
        paymentMethod.processPayment();
    }

    public void processRefund() {
        paymentMethod.processRefund();
    }
}
