package com.icodeap.bankingtransactions.infrastructure.web.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateAccountRequest(
        @NotBlank
        String customerId,

        @Positive
        double initialBalance
) {
}
