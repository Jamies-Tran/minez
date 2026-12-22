package com.minez.iamservice.usermanagement.users.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsUserUuid;
import com.minez.iamservice.usermanagement.references.accounts.service.command.UsAccountDisableListUseCase;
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
public class UserDisableUseCase extends Command<UserUuid, User> {
    UserRepository users;
    UsAccountDisableListUseCase accountDisableListUseCase;

    @Override
    public Result<User> handle(UserUuid command) {
        UUID userUuid = command.userUuid();
        User user = disable(userUuid);
        List<UsAccount> accounts = disableAccount(userUuid);
        return Result.value(user.attachAccount(accounts));
    }

    private User disable(UUID userUuid) {
        return users.disable(userUuid)
                .orElseThrow(() -> UserException.exception(UserException.ExceptionType.NOT_FOUND));
    }

    private List<UsAccount> disableAccount(UUID userUuid) {
        UsUserUuid command = new UsUserUuid(userUuid);
        Result<List<UsAccount>> disabledList = accountDisableListUseCase.handle(command);
        return disabledList.data();
    }
}
