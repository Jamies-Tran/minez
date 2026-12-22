package com.minez.iamservice.usermanagement.references.accounts.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsAccountCreate;
import com.minez.iamservice.usermanagement.references.accounts.domain.error.UsAccountException;
import com.minez.iamservice.usermanagement.references.accounts.repository.UsAccountRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UsAccountCreateUseCase extends Command<UsAccountCreate, UsAccount> {
    UsAccountRepository accounts;

    @Override
    public Result<UsAccount> handle(UsAccountCreate command) {
        validateCommand(command);
        UsAccount usAccount = UsAccount.applyCommand(command);
        UsAccount saved = accounts.save(usAccount);
        return Result.value(saved);
    }

    private void validateCommand(UsAccountCreate command) {
        String username = command.username();
        Boolean dup = accounts.existsByUsername(username);
        if (dup) {
            throw UsAccountException.exception(UsAccountException.ExceptionType.USERNAME_DUPLICATED);
        }
    }
}
