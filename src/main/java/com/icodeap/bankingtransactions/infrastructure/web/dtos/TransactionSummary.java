package com.icodeap.bankingtransactions.infrastructure.web.dtos;

public record TransactionSummary(
        String id,
        String type,
        double amount
) {
}
