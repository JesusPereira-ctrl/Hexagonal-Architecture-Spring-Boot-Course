package com.icodeap.bankingtransactions.application.dtos;

public record TransactionDto(
        String id,
        String type,
        double amount
) {
}
