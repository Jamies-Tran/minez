package com.minez.iamservice.accountmanagement.accounts.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountCreate;
import com.minez.iamservice.accountmanagement.accounts.domain.error.AccountException;
import com.minez.iamservice.accountmanagement.accounts.repository.AccountRepository;
import com.minez.iamservice.accountmanagement.references.users.domain.AcExistUser;
import com.minez.iamservice.accountmanagement.references.users.domain.argument.AcUserUuid;
import com.minez.iamservice.accountmanagement.references.users.service.query.AcUserCheckExistUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountCreateUseCase extends Command<AccountCreate, Account> {
    AccountRepository accounts;
    AcUserCheckExistUseCase userCheckExistUseCase;

    @Override
    public Result<Account> handle(AccountCreate command) {
        validateCommand(command);
        Account account = Account.applyCommand(command);
        Account saved = accounts.save(account);
        return Result.value(saved);
    }

    private void validateCommand(AccountCreate command) {
        String username = command.username();
        Boolean dup = accounts.existsByUsername(username);
        if (dup) {
            throw AccountException.exception(AccountException.ExceptionType.USERNAME_DUPLICATED);
        }
        UUID userUuid = command.userUuid();
        Boolean checkUserUuid = checkUserUuid(userUuid);
        if(!checkUserUuid) {
            throw AccountException.exception(AccountException.ExceptionType.USER_NOT_FOUND);
        }
    }

    private Boolean checkUserUuid(UUID userUuid) {
        AcUserUuid query = new AcUserUuid(userUuid);
        Result<AcExistUser> check = userCheckExistUseCase.handle(query);
        return check.data().exist();
    }
}
