package com.icodeap.bankingtransactions.application.services;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.MapToAccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.WithdrawMoneyCommand;
import com.icodeap.bankingtransactions.application.ports.in.WithdrawMoneyUseCase;
import com.icodeap.bankingtransactions.domain.exceptions.AccountNotFoundException;
import com.icodeap.bankingtransactions.domain.models.Account;
import com.icodeap.bankingtransactions.domain.models.AccountId;
import com.icodeap.bankingtransactions.domain.models.Money;
import com.icodeap.bankingtransactions.domain.ports.out.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WithdrawMoneyService implements WithdrawMoneyUseCase {

    private final AccountRepository accountRepository;

    public WithdrawMoneyService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public AccountDetailsDto withdraw(WithdrawMoneyCommand command) {
        AccountId accountId = new AccountId(command.accountId());

        Account account = this.accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(command.accountId()));

        account.withdraw(Money.of(command.amount()));

        this.accountRepository.save(account);

        return MapToAccountDetailsDto.from(account);
    }
}
