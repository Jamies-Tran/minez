package com.minez.iamservice.accountmanagement.accounts.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountUuid;
import com.minez.iamservice.accountmanagement.accounts.domain.error.AccountException;
import com.minez.iamservice.accountmanagement.accounts.repository.AccountRepository;
import com.minez.iamservice.accountmanagement.references.users.domain.AcExistUser;
import com.minez.iamservice.accountmanagement.references.users.domain.argument.AcAccountUuid;
import com.minez.iamservice.accountmanagement.references.users.service.query.AcUserOfAccountCheckExistUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountDisableUseCase extends Command<AccountUuid, Account> {
    AccountRepository accounts;
    AcUserOfAccountCheckExistUseCase userOfAccountCheckExistUseCase;

    @Override
    public Result<Account> handle(AccountUuid command) {
        validateCommand(command);
        UUID accountUuid = command.accountUuid();
        Account disable = disable(accountUuid);
        return Result.value(disable);
    }

    private void validateCommand(AccountUuid command) {
        UUID accountUuid = command.accountUuid();
        Boolean checkUserEnable = checkUserEnable(accountUuid);
        if(!checkUserEnable){
            throw AccountException.exception(AccountException.ExceptionType.USER_NOT_VALID);
        }
    }

    private Account disable(UUID accountUuid) {
        return accounts.disable(accountUuid)
                .orElseThrow(() -> AccountException.exception(AccountException.ExceptionType.ACCOUNT_NOT_FOUND));
    }

    private Boolean checkUserEnable(UUID accountUuid) {
        AcAccountUuid query = new AcAccountUuid(accountUuid);
        Result<AcExistUser> check = userOfAccountCheckExistUseCase.handle(query);
        return check.data().exist();
    }
}
