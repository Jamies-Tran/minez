package com.minez.iamservice.accountmanagement.accounts.domain.argument;

import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountChangePasswordRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record AccountChangePassword(
        @NonNull
        UUID accountUuid,

        @NonNull
        String oldPassword,

        @NonNull
        String newPassword
) {
        public static AccountChangePassword applyRequest(UUID accountUuid, AccountChangePasswordRequest request) {
                return AccountChangePassword.builder()
                        .accountUuid(accountUuid)
                        .oldPassword(request.oldPassword())
                        .newPassword(request.newPassword())
                        .build();
        }
}
