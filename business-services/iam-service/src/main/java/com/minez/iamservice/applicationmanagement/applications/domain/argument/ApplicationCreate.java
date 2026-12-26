package com.minez.iamservice.applicationmanagement.applications.domain.argument;

import com.minez.iamservice.applicationmanagement.applications.controller.model.ApplicationCreateRequest;
import lombok.Builder;
import lombok.NonNull;

@Builder
public record ApplicationCreate(
        @NonNull
        String applicationName,
        String avatarUrl,
        @NonNull
        String baseUrl,
        @NonNull
        String loginUrl,
        @NonNull
        String logoutUrl,
        String description,
        Boolean isEnabled
) {
        public static ApplicationCreate applyRequest(ApplicationCreateRequest request) {
                return ApplicationCreate.builder()
                        .applicationName(request.applicationName())
                        .avatarUrl(request.avatarUrl())
                        .baseUrl(request.baseUrl())
                        .loginUrl(request.loginUrl())
                        .logoutUrl(request.logoutUrl())
                        .description(request.description())
                        .isEnabled(request.isEnabled())
                        .build();
        }
}
