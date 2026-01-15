package com.imdmanuel.design_test.payment;

import java.math.BigDecimal;

public interface PaymentGateway {
    void processPayment(String accountNo, BigDecimal amount);
}
