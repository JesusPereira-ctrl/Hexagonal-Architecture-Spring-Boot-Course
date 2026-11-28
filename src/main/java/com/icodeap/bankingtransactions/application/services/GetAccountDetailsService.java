package com.icodeap.bankingtransactions.application.services;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.MapToAccountDetailsDto;
import com.icodeap.bankingtransactions.application.ports.in.GetAccountDetailsUseCase;
import com.icodeap.bankingtransactions.domain.exceptions.AccountNotFoundException;
import com.icodeap.bankingtransactions.domain.models.Account;
import com.icodeap.bankingtransactions.domain.models.AccountId;
import com.icodeap.bankingtransactions.domain.ports.out.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetAccountDetailsService implements GetAccountDetailsUseCase {

    private final AccountRepository accountRepository;

    public GetAccountDetailsService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDetailsDto getById(String accountId) {
        AccountId id = new AccountId(accountId);

        Account account = this.accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        return MapToAccountDetailsDto.from(account);
    }
}
