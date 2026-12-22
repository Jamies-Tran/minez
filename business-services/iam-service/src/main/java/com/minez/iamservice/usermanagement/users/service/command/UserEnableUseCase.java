package com.minez.iamservice.usermanagement.users.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsUserUuid;
import com.minez.iamservice.usermanagement.references.accounts.service.command.UsAccountEnableListUseCase;
import com.minez.iamservice.usermanagement.users.domain.User;
import com.minez.iamservice.usermanagement.users.domain.argument.UserUuid;
import com.minez.iamservice.usermanagement.users.domain.error.UserException;
import com.minez.iamservice.usermanagement.users.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserEnableUseCase extends Command<UserUuid, User> {
    UserRepository users;
    UsAccountEnableListUseCase accountEnableListUseCase;

    @Override
    public Result<User> handle(UserUuid command) {
        UUID userUuid = command.userUuid();
        User enabled = enable(userUuid);
        List<UsAccount> enabledAccounts = enableAccount(userUuid);
        return Result.value(enabled.attachAccount(enabledAccounts));
    }

    private User enable(UUID userUuid) {
        return users.enable(userUuid)
                .orElseThrow(() -> UserException.exception(UserException.ExceptionType.NOT_FOUND));
    }

    private List<UsAccount> enableAccount(UUID userUuid) {
        UsUserUuid command = new UsUserUuid(userUuid);
        Result<List<UsAccount>> enable = accountEnableListUseCase.handle(command);
        return enable.data();
    }
}
