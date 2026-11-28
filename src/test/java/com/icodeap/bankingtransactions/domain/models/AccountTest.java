package com.icodeap.bankingtransactions.domain.models;

import com.icodeap.bankingtransactions.domain.exceptions.InsufficientBalanceException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    void should_deposit_money_correctly() {
        Account account = new Account(AccountId.newId(), "123", Money.of(100));

        account.deposit(Money.of(50));

        assertEquals(Money.of(150).getAmount(), account.getBalance().getAmount());
        assertFalse(account.getTransactions().isEmpty());
        assertEquals(TransactionType.DEPOSIT, account.getTransactions().getFirst().getTransactionType());
    }

    @Test
    void should_not_allow_withdraw_when_insufficient_balance() {
        Account account = new Account(AccountId.newId(), "123", Money.of(100));

        InsufficientBalanceException ex = assertThrows(
                InsufficientBalanceException.class,
                () -> account.withdraw(Money.of(150))
        );

        assertNotNull(ex.getMessage());
        assertEquals(Money.of(100).getAmount(), account.getBalance().getAmount());
        assertTrue(account.getTransactions().isEmpty());
    }
}
