package com.minez.iamservice.usermanagement.users.domain;

import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import lombok.Builder;

import java.util.UUID;

@Builder
public record Account(
        Long accountId,
        UUID accountUuid,
        String username,
        Boolean isEnabled
) {
    public static Account convertFrom(UsAccount usAccount) {
        return Account.builder()
                .accountId(usAccount.accountId())
                .accountUuid(usAccount.accountUuid())
                .username(usAccount.username())
                .isEnabled(usAccount.isEnabled())
                .build();
    }
}
