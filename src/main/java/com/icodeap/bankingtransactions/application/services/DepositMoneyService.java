package com.icodeap.bankingtransactions.application.services;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.DepositMoneyCommand;
import com.icodeap.bankingtransactions.application.dtos.MapToAccountDetailsDto;
import com.icodeap.bankingtransactions.application.ports.in.DepositMoneyUseCase;
import com.icodeap.bankingtransactions.domain.exceptions.AccountNotFoundException;
import com.icodeap.bankingtransactions.domain.models.Account;
import com.icodeap.bankingtransactions.domain.models.AccountId;
import com.icodeap.bankingtransactions.domain.models.Money;
import com.icodeap.bankingtransactions.domain.ports.out.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepositMoneyService implements DepositMoneyUseCase {

    private final AccountRepository accountRepository;

    public DepositMoneyService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public AccountDetailsDto deposit(DepositMoneyCommand command) {
        AccountId accountId = new AccountId(command.accountId());

        Account account = this.accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(command.accountId()));

        account.deposit(Money.of(command.amount()));

        this.accountRepository.save(account);

        return MapToAccountDetailsDto.from(account);
    }
}
