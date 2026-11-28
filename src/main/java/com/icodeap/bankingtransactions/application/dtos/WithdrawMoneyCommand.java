package com.icodeap.bankingtransactions.application.dtos;

public record WithdrawMoneyCommand(
        String accountId,
        double amount
) {
}
