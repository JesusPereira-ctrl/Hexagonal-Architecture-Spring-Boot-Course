package com.icodeap.bankingtransactions.application.dtos;

import com.icodeap.bankingtransactions.domain.models.Account;
import com.icodeap.bankingtransactions.domain.models.Transaction;

import java.util.List;

public class MapToAccountDetailsDto {

    public static AccountDetailsDto from(Account account) {
        List<TransactionDto> transactionsDto = account.getTransactions().stream()
                .map(MapToAccountDetailsDto::mapTransaction)
                .toList();

        return new AccountDetailsDto(
                account.getId().value(),
                account.getCustomerId(),
                account.getBalance().getAmount().doubleValue(),
                transactionsDto
        );
    }

    private static TransactionDto mapTransaction(Transaction transaction) {
        return new TransactionDto(
                transaction.getId(),
                transaction.getTransactionType().name(),
                transaction.getAmount().getAmount().doubleValue()
        );
    }
}
