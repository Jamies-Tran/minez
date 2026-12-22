package com.minez.iamservice.usermanagement.references.accounts.domain;

import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsAccountCreate;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record UsAccount(
        Long accountId,
        UUID accountUuid,
        UUID userUuid,
        String username,
        String password,
        Boolean isEnabled,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static UsAccount applyCommand(UsAccountCreate command) {
        return UsAccount.builder()
                .userUuid(command.userUuid())
                .username(command.username())
                .password(command.password())
                .build();
    }
}
