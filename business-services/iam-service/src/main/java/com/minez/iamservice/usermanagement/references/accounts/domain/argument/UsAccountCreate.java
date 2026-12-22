package com.minez.iamservice.usermanagement.references.accounts.domain.argument;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UsAccountCreate(
        UUID userUuid,
        String username,
        String password
) {
    public static UsAccountCreate apply(UUID userUuid, String username, String password) {
        return new UsAccountCreate(userUuid, username, password);
    }
}
