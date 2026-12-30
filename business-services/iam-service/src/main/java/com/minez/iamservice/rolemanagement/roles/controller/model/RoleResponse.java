package com.minez.iamservice.rolemanagement.roles.controller.model;

import com.minez.iamservice.rolemanagement.roles.domain.Role;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record RoleResponse(
        Long roleId,
        UUID roleUuid,
        UUID applicationUuid,
        String roleCode,
        String roleName,
        Boolean isEnabled,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static RoleResponse applyDomain(Role domain) {
        return RoleResponse.builder()
                .roleId(domain.roleId())
                .roleUuid(domain.roleUuid())
                .applicationUuid(domain.applicationUuid())
                .roleCode(domain.roleCode())
                .roleName(domain.roleName())
                .isEnabled(domain.isEnabled())
                .createdBy(domain.createdBy())
                .createdAt(domain.createdAt())
                .updatedBy(domain.updatedBy())
                .updatedAt(domain.updatedAt())
                .build();
    }
}
