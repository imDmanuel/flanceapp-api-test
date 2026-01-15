package com.imdmanuel.design_test.exception;

public class DuplicateBankAccountException extends RuntimeException {
    public DuplicateBankAccountException(String message) {
        super(message);
    }
}
