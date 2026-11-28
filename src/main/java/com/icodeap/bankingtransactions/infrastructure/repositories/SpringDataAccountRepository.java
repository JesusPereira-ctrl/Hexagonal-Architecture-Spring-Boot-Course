package com.icodeap.bankingtransactions.infrastructure.repositories;

import com.icodeap.bankingtransactions.infrastructure.persistence.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, String> {
}
