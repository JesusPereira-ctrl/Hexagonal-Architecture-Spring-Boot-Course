package com.icodeap.bankingtransactions.application.dtos;

public record CreateAccountCommand(
        String customerId,
        double initialBalance
) {
}
