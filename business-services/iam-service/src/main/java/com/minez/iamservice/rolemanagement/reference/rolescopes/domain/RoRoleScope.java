package com.minez.iamservice.rolemanagement.reference.rolescopes.domain;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record RoRoleScope(
        Long roleScopeId,
        UUID roleUuid,
        UUID scopeUuid,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
}
