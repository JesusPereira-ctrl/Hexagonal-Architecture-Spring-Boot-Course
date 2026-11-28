package com.icodeap.bankingtransactions.application.ports.in;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.DepositMoneyCommand;

public interface DepositMoneyUseCase {

    AccountDetailsDto deposit(DepositMoneyCommand command);
}
