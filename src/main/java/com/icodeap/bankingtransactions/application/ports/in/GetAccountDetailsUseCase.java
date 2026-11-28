package com.icodeap.bankingtransactions.application.ports.in;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;

public interface GetAccountDetailsUseCase {

    AccountDetailsDto getById(String accountId);
}
