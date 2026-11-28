package com.icodeap.bankingtransactions.application.services;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.CreateAccountCommand;
import com.icodeap.bankingtransactions.application.dtos.MapToAccountDetailsDto;
import com.icodeap.bankingtransactions.application.ports.in.CreateAccountUseCase;
import com.icodeap.bankingtransactions.domain.models.Account;
import com.icodeap.bankingtransactions.domain.models.AccountId;
import com.icodeap.bankingtransactions.domain.models.Money;
import com.icodeap.bankingtransactions.domain.ports.out.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateAccountService implements CreateAccountUseCase {

    private final AccountRepository accountRepository;

    public CreateAccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public AccountDetailsDto createAccount(CreateAccountCommand command) {
        Account account = new Account(
                AccountId.newId(),
                command.customerId(),
                Money.of(command.initialBalance())
        );
        Account saved = this.accountRepository.save(account);
        return MapToAccountDetailsDto.from(saved);
    }
}
