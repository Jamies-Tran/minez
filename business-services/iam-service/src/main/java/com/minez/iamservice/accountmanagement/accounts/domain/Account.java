package com.minez.iamservice.accountmanagement.accounts.domain;

import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountCreate;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountUpdate;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record Account(
        Long accountId,
        UUID userUuid,
        UUID accountUuid,
        String username,
        String password,
        String firstName,
        String lastName,
        Boolean isEnabled,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static Account applyCommand(AccountCreate command) {
        return Account.builder()
                .userUuid(command.userUuid())
                .username(command.username())
                .password(command.password())
                .build();
    }

    public static Account applyCommand(AccountUpdate command) {
        return Account.builder()
                .username(command.username())
                .build();
    }
}
