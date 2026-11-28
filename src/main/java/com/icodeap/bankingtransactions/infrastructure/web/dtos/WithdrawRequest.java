package com.icodeap.bankingtransactions.infrastructure.web.dtos;

import jakarta.validation.constraints.Positive;

public record WithdrawRequest(
        @Positive
        double amount
) {
}
