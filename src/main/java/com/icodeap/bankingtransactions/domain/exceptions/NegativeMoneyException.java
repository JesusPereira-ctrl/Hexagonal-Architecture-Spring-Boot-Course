package com.icodeap.bankingtransactions.domain.exceptions;

public class NegativeMoneyException extends RuntimeException {
    public NegativeMoneyException(String message) {
        super(message);
    }
}
