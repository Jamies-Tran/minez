package com.minez.iamservice.applicationmanagement.applications.domain;

import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationCreate;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationUpdate;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record Application(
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
    public static Application applyCommand(ApplicationCreate command) {
        return Application.builder()
                .applicationName(command.applicationName())
                .avatarUrl(command.avatarUrl())
                .baseUrl(command.baseUrl())
                .loginUrl(command.loginUrl())
                .logoutUrl(command.logoutUrl())
                .description(command.description())
                .isEnabled(command.isEnabled())
                .build();
    }

    public static Application applyCommand(ApplicationUpdate command) {
        return Application.builder()
                .applicationName(command.applicationName())
                .avatarUrl(command.avatarUrl())
                .baseUrl(command.baseUrl())
                .loginUrl(command.loginUrl())
                .logoutUrl(command.logoutUrl())
                .description(command.description())
                .build();
    }
}
