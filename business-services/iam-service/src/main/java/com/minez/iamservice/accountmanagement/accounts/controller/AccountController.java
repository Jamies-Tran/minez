package com.minez.iamservice.accountmanagement.accounts.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountChangePasswordRequest;
import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountCreateRequest;
import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountResponse;
import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountUpdateRequest;
import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.*;
import com.minez.iamservice.accountmanagement.accounts.service.command.*;
import com.minez.iamservice.accountmanagement.accounts.service.query.AccountSearchPageUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/accounts")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountController {
    AccountSearchPageUseCase accountSearchPageUseCase;
    AccountCreateUseCase accountCreateUseCase;
    AccountUpdateUseCase accountUpdateUseCase;
    AccountChangePasswordUseCase accountChangePasswordUseCase;
    AccountDisableUseCase accountDisableUseCase;
    AccountEnableUseCase accountEnableUseCase;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<AccountResponse> findAll(
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") Boolean isEnabled,
            @RequestParam(required = false, defaultValue = "") List<UUID> userUuids,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat List<LocalDateTime> createdAtRange,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        AccountSearch query = new AccountSearch(search,  isEnabled, userUuids, createdAtRange, sorter, current, pageSize);
        Result<Page<Account>> find = accountSearchPageUseCase.handle(query);
        Page<Account> accounts = find.data();
        Page<AccountResponse> responses = accounts.map(AccountResponse::applyDomain);
        return ApiResponse.page(responses);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<AccountResponse> create(@RequestParam UUID userUuid, @RequestBody @Validated AccountCreateRequest request) {
        AccountCreate command = AccountCreate.applyRequest(userUuid, request);
        Result<Account> create = accountCreateUseCase.handle(command);
        Account account = create.data();
        AccountResponse accountResponse = AccountResponse.applyDomain(account);
        return ApiResponse.value(accountResponse);
    }

    @PutMapping("/{accountUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<AccountResponse> update(@PathVariable UUID accountUuid, @RequestBody @Validated AccountUpdateRequest request) {
        AccountUpdate command =  AccountUpdate.applyRequest(accountUuid, request);
        Result<Account> update = accountUpdateUseCase.handle(command);
        Account account = update.data();
        AccountResponse accountResponse = AccountResponse.applyDomain(account);
        return ApiResponse.value(accountResponse);
    }

    @PatchMapping("/{accountUuid}/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void changePassword(@PathVariable UUID accountUuid, @RequestBody @Validated AccountChangePasswordRequest request) {
        AccountChangePassword command = AccountChangePassword.applyRequest(accountUuid, request);
        accountChangePasswordUseCase.handle(command);
    }

    @PatchMapping("/{accountUuid}/disable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<AccountResponse> disable(@PathVariable UUID accountUuid) {
        AccountUuid command = new AccountUuid(accountUuid);
        Result<Account> disabled = accountDisableUseCase.handle(command);
        Account account = disabled.data();
        AccountResponse accountResponse = AccountResponse.applyDomain(account);
        return ApiResponse.value(accountResponse);
    }

    @PatchMapping("/{accountUuid}/enable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<AccountResponse> enable(@PathVariable UUID accountUuid) {
        AccountUuid command = new AccountUuid(accountUuid);
        Result<Account> disabled = accountDisableUseCase.handle(command);
        Account account = disabled.data();
        AccountResponse accountResponse = AccountResponse.applyDomain(account);
        return ApiResponse.value(accountResponse);
    }
}
