package com.minez.iamservice.rolemanagement.roles.domain;

import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleCreate;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUpdate;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record Role(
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
    public static Role applyCommand(RoleCreate command) {
        return Role.builder()
                .applicationUuid(command.applicationUuid())
                .roleCode(command.roleCode())
                .roleName(command.roleName())
                .isEnabled(command.isEnabled())
                .build();
    }

    public static Role applyCommand(RoleUpdate command) {
        return Role.builder()
                .applicationUuid(command.applicationUuid())
                .roleCode(command.roleCode())
                .roleName(command.roleName())
                .build();
    }
}
