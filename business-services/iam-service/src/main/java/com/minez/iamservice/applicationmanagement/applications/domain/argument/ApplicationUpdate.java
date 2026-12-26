package com.minez.iamservice.applicationmanagement.applications.domain.argument;

import com.minez.iamservice.applicationmanagement.applications.controller.model.ApplicationUpdateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record ApplicationUpdate(
        UUID applicationUuid,
        @NonNull
        String applicationName,
        String avatarUrl,
        @NonNull
        String baseUrl,
        @NonNull
        String loginUrl,
        @NonNull
        String logoutUrl,
        String description
) {
    public static ApplicationUpdate applyRequest(UUID applicationUuid, ApplicationUpdateRequest request) {
        return ApplicationUpdate.builder()
                .applicationUuid(applicationUuid)
                .applicationName(request.applicationName())
                .avatarUrl(request.avatarUrl())
                .baseUrl(request.baseUrl())
                .loginUrl(request.loginUrl())
                .logoutUrl(request.logoutUrl())
                .description(request.description())
                .build();
    }
}
