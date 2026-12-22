package com.minez.iamservice.usermanagement.users.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsUserUuid;
import com.minez.iamservice.usermanagement.references.accounts.service.query.UsAccountSearchListUseCase;
import com.minez.iamservice.usermanagement.users.domain.Account;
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
public class UserSearchDetailUseCase extends Query<UserUuid, User> {
    UserRepository users;
    UsAccountSearchListUseCase accountSearchListUseCase;

    @Override
    public Result<User> handle(UserUuid query) {
        UUID userUuid = query.userUuid();
        User user = getUser(userUuid);
        List<UsAccount> accounts = getAccounts(userUuid);
        return Result.value(user.attachAccount(accounts));
    }

    private User getUser(UUID userUuid) {
        return users.findByUserUuid(userUuid)
                .orElseThrow(() -> UserException.exception(UserException.ExceptionType.NOT_FOUND));
    }

    private List<UsAccount> getAccounts(UUID userUuid) {
        UsUserUuid query = new UsUserUuid(userUuid);
        Result<List<UsAccount>> find = accountSearchListUseCase.handle(query);
        return find.data();
    }
}
