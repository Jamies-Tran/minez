package com.minez.iamservice.usermanagement.users.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsAccountCreate;
import com.minez.iamservice.usermanagement.references.accounts.service.command.UsAccountCreateUseCase;
import com.minez.iamservice.usermanagement.users.domain.User;
import com.minez.iamservice.usermanagement.users.domain.argument.UserCreate;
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
public class UserCreateUseCase extends Command<UserCreate, User> {
    UserRepository users;
    UsAccountCreateUseCase accountCreateUseCase;

    @Override
    public Result<User> handle(UserCreate command) {
        validateCommand(command);
        User user = User.applyCommand(command);
        User saved = users.save(user);
        UUID userUuid = saved.userUuid();
        UsAccount account = createAccount(userUuid, command);
        return Result.value(saved.attachAccount(List.of(account)));
    }

    private void validateCommand(UserCreate command) {
        String phone = command.phone();
        Boolean phoneDup = users.existsByPhone(phone);
        if(phoneDup){
            throw UserException.exception(UserException.ExceptionType.PHONE_DUPLICATED);
        }
        String email = command.email();
        Boolean emailDup = users.existsByEmail(email);
        if(emailDup){
            throw UserException.exception(UserException.ExceptionType.EMAIL_DUPLICATED);
        }
    }

    private UsAccount createAccount(UUID userUuid, UserCreate command) {
        String username = command.username();
        String password = command.password();
        UsAccountCreate createAccountCommand = UsAccountCreate.apply(userUuid, username, password);
        Result<UsAccount> create = accountCreateUseCase.handle(createAccountCommand);
        return create.data();
    }
}
