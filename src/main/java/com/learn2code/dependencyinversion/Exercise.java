package com.learn2code.dependencyinversion;

public class Exercise {
    public static void main(String[] args) {
        PaymentManager paymentManager = new PaymentManager(new Payoneer());
        paymentManager.processPayment();
        paymentManager.processRefund();
    }
}
