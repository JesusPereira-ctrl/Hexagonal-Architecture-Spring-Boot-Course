package com.icodeap.bankingtransactions.application.ports.in;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.CreateAccountCommand;

public interface CreateAccountUseCase {

    AccountDetailsDto createAccount(CreateAccountCommand command);
}
