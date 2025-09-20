package com.learn2code.dependencyinversion;

public class Payoneer implements IPaymentMethod {
    @Override
    public void processPayment() {
        System.out.println("Processing Payment through Payoneer");
    }

    @Override
    public void processRefund() {
        System.out.println("Processing Refund through Payoneer");
    }
}
