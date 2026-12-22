package com.minez.iamservice.accountmanagement.accounts.domain.argument;

import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountCreateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record AccountCreate(
        @NonNull
        UUID userUuid,

        @NonNull
        String username,

        @NonNull
        String password
) {
    public static AccountCreate applyRequest(UUID userUuid, AccountCreateRequest request) {
        return AccountCreate.builder()
                .userUuid(userUuid)
                .username(request.username())
                .password(request.password())
                .build();
    }
}
