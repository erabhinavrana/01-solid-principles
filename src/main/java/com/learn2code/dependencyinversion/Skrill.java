package com.learn2code.dependencyinversion;

public class Skrill implements IPaymentMethod {
    @Override
    public void processPayment() {
        System.out.println("Processing Payment through Skrill");
    }

    @Override
    public void processRefund() {
        System.out.println("Processing Refund through Skrill");
    }
}
