package com.minez.iamservice.permissionmanagement.permissions.controller.model;

import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record PermissionResponse(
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
    public static PermissionResponse applyDomain(Permission domain) {
        return PermissionResponse.builder()
                .permissionId(domain.permissionId())
                .scopeUuid(domain.scopeUuid())
                .permissionUuid(domain.permissionUuid())
                .permissionCode(domain.permissionCode())
                .permissionName(domain.permissionName())
                .isEnabled(domain.isEnabled())
                .createdBy(domain.createdBy())
                .createdAt(domain.createdAt())
                .updatedBy(domain.updatedBy())
                .updatedAt(domain.updatedAt())
                .build();
    }
}
