package com.minez.iamservice.applicationmanagement.applications.controller.model;

import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record ApplicationResponse(
        Long applicationId,
        UUID applicationUuid,
        String applicationName,
        String avatarUrl,
        String baseUrl,
        String loginUrl,
        String logoutUrl,
        String description,
        Boolean isEnabled,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static ApplicationResponse applyDomain(Application domain) {
        return ApplicationResponse.builder()
                .applicationId(domain.applicationId())
                .applicationUuid(domain.applicationUuid())
                .applicationName(domain.applicationName())
                .avatarUrl(domain.avatarUrl())
                .baseUrl(domain.baseUrl())
                .loginUrl(domain.loginUrl())
                .logoutUrl(domain.logoutUrl())
                .description(domain.description())
                .isEnabled(domain.isEnabled())
                .createdBy(domain.createdBy())
                .createdAt(domain.createdAt())
                .updatedBy(domain.updatedBy())
                .updatedAt(domain.updatedAt())
                .build();
    }
}
