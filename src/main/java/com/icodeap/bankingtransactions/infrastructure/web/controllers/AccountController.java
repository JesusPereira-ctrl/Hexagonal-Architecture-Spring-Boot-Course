package com.icodeap.bankingtransactions.infrastructure.web.controllers;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.CreateAccountCommand;
import com.icodeap.bankingtransactions.application.dtos.DepositMoneyCommand;
import com.icodeap.bankingtransactions.application.dtos.WithdrawMoneyCommand;
import com.icodeap.bankingtransactions.application.ports.in.CreateAccountUseCase;
import com.icodeap.bankingtransactions.application.ports.in.DepositMoneyUseCase;
import com.icodeap.bankingtransactions.application.ports.in.GetAccountDetailsUseCase;
import com.icodeap.bankingtransactions.application.ports.in.WithdrawMoneyUseCase;
import com.icodeap.bankingtransactions.infrastructure.web.dtos.AccountResponse;
import com.icodeap.bankingtransactions.infrastructure.web.dtos.CreateAccountRequest;
import com.icodeap.bankingtransactions.infrastructure.web.dtos.DepositRequest;
import com.icodeap.bankingtransactions.infrastructure.web.dtos.WithdrawRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountController {

    private final CreateAccountUseCase createAccountUseCase;
    private final DepositMoneyUseCase depositMoneyUseCase;
    private final WithdrawMoneyUseCase withdrawMoneyUseCase;
    private final GetAccountDetailsUseCase getAccountDetailsUseCase;

    @PostMapping
    public ResponseEntity<AccountResponse> create(@RequestBody @Valid CreateAccountRequest request) {
        CreateAccountCommand command = new CreateAccountCommand(request.customerId(), request.initialBalance());
        AccountDetailsDto dto = createAccountUseCase.createAccount(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.fromDto(dto));
    }

    @PostMapping("/deposit/{id}")
    public ResponseEntity<AccountResponse> deposit(@PathVariable String id, @RequestBody @Valid DepositRequest request) {
        DepositMoneyCommand command = new DepositMoneyCommand(id, request.amount());
        AccountDetailsDto dto = depositMoneyUseCase.deposit(command);
        return ResponseEntity.status(HttpStatus.OK).body(AccountResponse.fromDto(dto));
    }

    @PostMapping("/withdraw/{id}")
    public ResponseEntity<AccountResponse> withdraw(@PathVariable String id, @RequestBody @Valid WithdrawRequest request) {
        WithdrawMoneyCommand command = new WithdrawMoneyCommand(id, request.amount());
        AccountDetailsDto dto = withdrawMoneyUseCase.withdraw(command);
        return ResponseEntity.status(HttpStatus.OK).body(AccountResponse.fromDto(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getById(@PathVariable String id) {
        AccountDetailsDto dto = getAccountDetailsUseCase.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(AccountResponse.fromDto(dto));
    }
}
