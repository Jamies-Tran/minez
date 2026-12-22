package com.minez.iamservice.usermanagement.users.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.users.domain.User;
import com.minez.iamservice.usermanagement.users.domain.argument.UserUpdate;
import com.minez.iamservice.usermanagement.users.domain.error.UserException;
import com.minez.iamservice.usermanagement.users.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserUpdateUseCase extends Command<UserUpdate, User> {
    UserRepository users;

    @Override
    public Result<User> handle(UserUpdate command) {
        validateCommand(command);
        UUID userUuid = command.userUuid();
        User user = User.applyCommand(command);
        User updated = update(userUuid, user);
        return Result.value(updated);
    }

    private void validateCommand(UserUpdate command) {
        UUID userUuid = command.userUuid();
        String phone = command.phone();
        Boolean dupPhone = users.existsByPhoneAndNotUserUuid(phone, userUuid);
        if (dupPhone) {
            throw UserException.exception(UserException.ExceptionType.PHONE_DUPLICATED);
        }
        String email = command.email();
        Boolean dupEmail = users.existsByEmailAndNotUserUuid(email, userUuid);
        if (dupEmail) {
            throw UserException.exception(UserException.ExceptionType.EMAIL_DUPLICATED);
        }
    }

    private User update(UUID userUuid, User user) {
        return users.update(userUuid, user)
                .orElseThrow(() ->  UserException.exception(UserException.ExceptionType.NOT_FOUND));
    }
}
