package com.icodeap.bankingtransactions.domain.models;

import java.util.UUID;

public record AccountId(
        String value
) {

    public static AccountId newId() {
        return new AccountId(UUID.randomUUID().toString());
    }
}
