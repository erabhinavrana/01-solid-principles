package com.learn2code.dependencyinversion;

public interface IPaymentMethod {
    void processPayment();

    void processRefund();
}
