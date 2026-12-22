package com.minez.iamservice.usermanagement.users.controller.models;

import com.minez.iamservice.usermanagement.users.domain.Account;
import lombok.Builder;

import java.util.UUID;

@Builder
public record AccountResponse(
        Long accountId,
        UUID accountUuid,
        String username,
        Boolean isEnabled
) {
    public static AccountResponse applyDomain(Account domain) {
        return AccountResponse.builder()
                .accountId(domain.accountId())
                .accountUuid(domain.accountUuid())
                .username(domain.username())
                .isEnabled(domain.isEnabled())
                .build();
    }
}
