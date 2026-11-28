package com.icodeap.bankingtransactions.application.ports.in;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.WithdrawMoneyCommand;

public interface WithdrawMoneyUseCase {

    AccountDetailsDto withdraw(WithdrawMoneyCommand command);
}
