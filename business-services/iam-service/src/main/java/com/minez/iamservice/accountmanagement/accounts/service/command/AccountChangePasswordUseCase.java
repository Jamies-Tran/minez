package com.minez.iamservice.accountmanagement.accounts.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountChangePassword;
import com.minez.iamservice.accountmanagement.accounts.domain.error.AccountException;
import com.minez.iamservice.accountmanagement.accounts.repository.AccountRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountChangePasswordUseCase extends Command<AccountChangePassword, Void> {
    AccountRepository accounts;
    PasswordEncoder passwordEncoder;

    @Override
    public Result<Void> handle(AccountChangePassword command) {
        validateCommand(command);
        UUID accountUuid = command.accountUuid();
        String newPassword = command.newPassword();
        updatePassword(accountUuid, newPassword);
        return null;
    }

    private void validateCommand(AccountChangePassword command) {
        UUID accountUuid = command.accountUuid();
        String oldPassword = command.oldPassword();
        String currentPassword = accounts.findPasswordByAccountUuid(accountUuid);
        if(!passwordEncoder.matches(oldPassword, currentPassword)) {
            throw AccountException.exception(AccountException.ExceptionType.OLD_PASSWORD_NOT_VALID);
        }
    }

    private void updatePassword(UUID accountUuid, String newPassword) {
        accounts.updatePassword(accountUuid, newPassword)
                .orElseThrow(() -> AccountException.exception(AccountException.ExceptionType.ACCOUNT_NOT_FOUND));
    }
}
