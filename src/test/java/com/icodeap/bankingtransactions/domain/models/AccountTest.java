package com.icodeap.bankingtransactions.domain.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    @Test
    void should_deposit_money_correctly() {
        Account account = new Account(AccountId.newId(), "123", Money.of(100));

        account.deposit(Money.of(50));

        assertEquals(Money.of(150).getAmount(), account.getBalance().getAmount());
    }
}
