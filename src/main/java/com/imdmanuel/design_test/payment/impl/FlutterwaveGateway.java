package com.imdmanuel.design_test.payment.impl;

import java.math.BigDecimal;

import com.imdmanuel.design_test.payment.PaymentGateway;

public class FlutterwaveGateway implements PaymentGateway {
    @Override
    public void processPayment(String accountNo, BigDecimal amount) {
        System.out.println("Flutterwave payment of " + amount + " from account " + accountNo);
    }
}
