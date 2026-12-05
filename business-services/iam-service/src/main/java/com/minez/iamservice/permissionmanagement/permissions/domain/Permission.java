package com.minez.iamservice.permissionmanagement.permissions.domain;

import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionCreate;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionUpdate;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record Permission(
        Long permissionId,
        UUID scopeUuid,
        UUID permissionUuid,
        String permissionCode,
        String permissionName,
        Boolean isEnabled,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static Permission applyCommand(PermissionCreate command) {
        return Permission.builder()
                .scopeUuid(command.scopeUuid())
                .permissionCode(command.permissionCode())
                .permissionName(command.permissionName())
                .isEnabled(command.isEnabled())
                .build();
    }

    public static Permission applyCommand(PermissionUpdate command) {
        return Permission.builder()
                .scopeUuid(command.scopeUuid())
                .permissionCode(command.permissionCode())
                .permissionName(command.permissionName())
                .build();
    }
}
