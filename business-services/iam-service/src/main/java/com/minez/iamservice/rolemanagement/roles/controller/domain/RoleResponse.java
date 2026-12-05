package com.minez.iamservice.rolemanagement.roles.controller.domain;

import com.minez.iamservice.rolemanagement.roles.domain.Role;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record RoleResponse(
        Long roleId,
        UUID roleUuid,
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
