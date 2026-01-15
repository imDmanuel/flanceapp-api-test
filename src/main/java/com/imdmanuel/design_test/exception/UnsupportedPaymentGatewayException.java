package com.imdmanuel.design_test.exception;

public class UnsupportedPaymentGatewayException extends RuntimeException {
    public UnsupportedPaymentGatewayException(String message) {
        super(message);
    }
}
