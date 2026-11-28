package com.icodeap.bankingtransactions.domain.models;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private final AccountId id;

    private final String customerId;

    private Money balance;

    private List<Transaction> transactions = new ArrayList<>();

    public Account(AccountId id, String customerId, Money initialBalance) {
        this.id = id;
        this.customerId = customerId;
        this.balance = initialBalance;
    }

    public void deposit(Money amount) {
        this.balance = this.balance.add(amount);
        this.transactions.add(new Transaction(TransactionType.DEPOSIT, amount));
    }

    public void withdraw(Money amount) {
        Money newBalance = this.balance.subtract(amount);
        this.balance = newBalance;
        this.transactions.add(new Transaction(TransactionType.WITHDRAW, amount));
    }
}
