package com.minez.iamservice.accountmanagement.accounts.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountUpdate;
import com.minez.iamservice.accountmanagement.accounts.domain.error.AccountException;
import com.minez.iamservice.accountmanagement.accounts.repository.AccountRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountUpdateUseCase extends Command<AccountUpdate, Account> {
    AccountRepository accounts;

    @Override
    public Result<Account> handle(AccountUpdate command) {
        validateCommand(command);
        UUID accountUuid = command.accountUuid();
        Account account = Account.applyCommand(command);
        Account updated =update(accountUuid, account);
        return Result.value(updated);
    }

    private void validateCommand(AccountUpdate command) {
        UUID accountUuid = command.accountUuid();
        Boolean existsAccountUuid = accounts.existsByAccountUuid(accountUuid);
        if(!existsAccountUuid) {
            throw AccountException.exception(AccountException.ExceptionType.ACCOUNT_NOT_FOUND);
        }
        String username = command.username();
        Boolean dupUsername = accounts.existsByUsernameAndAccountUuidNot(username, accountUuid);
        if(dupUsername) {
            throw AccountException.exception(AccountException.ExceptionType.USERNAME_DUPLICATED);
        }
    }

    private Account update(UUID accountUuid, Account account) {
        return accounts.update(accountUuid, account)
                .orElseThrow(() -> AccountException.exception(AccountException.ExceptionType.ACCOUNT_NOT_FOUND));
    }
}
