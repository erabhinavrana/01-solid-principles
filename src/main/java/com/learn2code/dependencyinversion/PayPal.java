package com.learn2code.dependencyinversion;

public class PayPal implements IPaymentMethod {
    @Override
    public void processPayment() {
        System.out.println("Processing Payment through PayPal");
    }

    @Override
    public void processRefund() {
        System.out.println("Processing Refund through PayPal");
    }
}
