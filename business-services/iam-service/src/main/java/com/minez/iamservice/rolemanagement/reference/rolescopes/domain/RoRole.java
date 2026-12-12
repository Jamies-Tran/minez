package com.minez.iamservice.rolemanagement.reference.rolescopes.domain;

import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record RoRole(
        Long roleId,
        UUID roleUuid,
        String roleCode,
        String roleName,
        Boolean isEnabled,
        List<RoScope>scopes
) {
    public static RoRole apply(Role role, List<RoScope> scopes) {
        return RoRole.builder()
                .roleId(role.roleId())
                .roleUuid(role.roleUuid())
                .roleCode(role.roleCode())
                .roleName(role.roleName())
                .isEnabled(role.isEnabled())
                .scopes(scopes)
                .build();
    }
}
