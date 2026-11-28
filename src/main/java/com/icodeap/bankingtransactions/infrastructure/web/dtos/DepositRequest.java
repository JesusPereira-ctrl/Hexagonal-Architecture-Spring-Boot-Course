package com.icodeap.bankingtransactions.infrastructure.web.dtos;

import jakarta.validation.constraints.Positive;

public record DepositRequest(
        @Positive
        double amount
) {
}
