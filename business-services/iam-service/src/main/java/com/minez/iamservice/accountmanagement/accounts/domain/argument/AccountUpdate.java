package com.minez.iamservice.accountmanagement.accounts.domain.argument;

import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountUpdateRequest;
import lombok.Builder;

import java.util.UUID;

@Builder
public record AccountUpdate(
        UUID accountUuid,
        String username
) {
    public static AccountUpdate applyRequest(UUID accountUuid, AccountUpdateRequest request) {
        return AccountUpdate.builder()
                .accountUuid(accountUuid)
                .username(request.username())
                .build();
    }
}
