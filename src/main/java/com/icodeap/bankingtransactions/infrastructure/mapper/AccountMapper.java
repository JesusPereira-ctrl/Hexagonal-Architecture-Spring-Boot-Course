package com.icodeap.bankingtransactions.infrastructure.mapper;

import com.icodeap.bankingtransactions.domain.models.*;
import com.icodeap.bankingtransactions.infrastructure.persistence.AccountEntity;
import com.icodeap.bankingtransactions.infrastructure.persistence.TransactionEntity;

public class AccountMapper {

    public static Account toDomain(AccountEntity entity) {
        Account account = new Account(
                new AccountId(entity.getId()),
                entity.getCustomerId(),
                Money.from(entity.getBalance())
        );

        entity.getTransactions().forEach(te -> {
            Transaction tx = new Transaction(
                    TransactionType.valueOf(te.getType()),
                    Money.from(te.getAmount())
            );
            account.getTransactions().add(tx);
        });

        return account;
    }

    public static AccountEntity toEntity(Account domain) {
        AccountEntity account = new AccountEntity();
        account.setId(domain.getId().value());
        account.setCustomerId(domain.getCustomerId());
        account.setBalance(domain.getBalance().getAmount());

        account.getTransactions().clear();

        domain.getTransactions().forEach(t -> {
            TransactionEntity te = new TransactionEntity();
            te.setId(t.getId());
            te.setType(t.getTransactionType().name());
            te.setAmount(t.getAmount().getAmount());
            account.addTransaction(te);
        });

        return account;
    }
}
