package com.icodeap.bankingtransactions.application.dtos;

import java.util.List;

public record AccountDetailsDto(
        String id,
        String customerId,
        double balance,
        List<TransactionDto> transactions
) {
}
