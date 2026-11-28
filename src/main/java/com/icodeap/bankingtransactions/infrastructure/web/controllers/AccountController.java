package com.icodeap.bankingtransactions.infrastructure.web.controllers;

import com.icodeap.bankingtransactions.application.dtos.AccountDetailsDto;
import com.icodeap.bankingtransactions.application.dtos.CreateAccountCommand;
import com.icodeap.bankingtransactions.application.ports.in.CreateAccountUseCase;
import com.icodeap.bankingtransactions.infrastructure.web.dtos.AccountResponse;
import com.icodeap.bankingtransactions.infrastructure.web.dtos.CreateAccountRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountController {

    private final CreateAccountUseCase createAccountUseCase;

    @PostMapping
    public ResponseEntity<AccountResponse> create(@RequestBody @Valid CreateAccountRequest request) {
        CreateAccountCommand command = new CreateAccountCommand(request.customerId(), request.initialBalance());
        AccountDetailsDto dto = createAccountUseCase.createAccount(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.fromDto(dto));
    }
}
