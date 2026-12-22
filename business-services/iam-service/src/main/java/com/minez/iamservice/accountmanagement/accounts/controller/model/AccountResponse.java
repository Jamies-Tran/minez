package com.minez.iamservice.accountmanagement.accounts.controller.model;

import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record AccountResponse(
        Long accountId,
        UUID userUuid,
        UUID accountUuid,
        String username,
        String firstName,
        String lastName,
        Boolean isEnabled,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static AccountResponse applyDomain(Account domain) {
        return AccountResponse.builder()
                .accountId(domain.accountId())
                .userUuid(domain.userUuid())
                .accountUuid(domain.accountUuid())
                .username(domain.username())
                .firstName(domain.firstName())
                .lastName(domain.lastName())
                .isEnabled(domain.isEnabled())
                .createdBy(domain.createdBy())
                .createdAt(domain.createdAt())
                .updatedBy(domain.updatedBy())
                .updatedAt(domain.updatedAt())
                .build();
    }
}
