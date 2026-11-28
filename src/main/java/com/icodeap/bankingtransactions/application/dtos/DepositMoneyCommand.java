package com.icodeap.bankingtransactions.application.dtos;

public record DepositMoneyCommand(
        String accountId,
        double amount
) {
}
