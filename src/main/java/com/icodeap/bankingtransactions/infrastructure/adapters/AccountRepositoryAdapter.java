package com.icodeap.bankingtransactions.infrastructure.adapters;

import com.icodeap.bankingtransactions.domain.models.Account;
import com.icodeap.bankingtransactions.domain.models.AccountId;
import com.icodeap.bankingtransactions.domain.ports.out.AccountRepository;
import com.icodeap.bankingtransactions.infrastructure.mapper.AccountMapper;
import com.icodeap.bankingtransactions.infrastructure.persistence.AccountEntity;
import com.icodeap.bankingtransactions.infrastructure.repositories.SpringDataAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountRepositoryAdapter implements AccountRepository {

    private final SpringDataAccountRepository springDataAccountRepository;

    @Override
    public Account save(Account account) {
        AccountEntity accountEntity = AccountMapper.toEntity(account);
        AccountEntity saved = springDataAccountRepository.save(accountEntity);
        return AccountMapper.toDomain(saved);
    }

    @Override
    public Optional<Account> findById(AccountId accountId) {
        return springDataAccountRepository.findById(accountId.value()).map(AccountMapper::toDomain);
    }
}
