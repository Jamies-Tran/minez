package com.minez.iamservice.rolemanagement.reference.rolescopes.controller.model;

import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRole;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record RoRoleResponse(
        Long roleId,
        UUID roleUuid,
        String roleCode,
        String roleName,
        Boolean isEnabled,
        List<RoScopeResponse> scopes
) {
    public static RoRoleResponse applyDomain(RoRole domain) {
        List<RoScope> scopeDomains = domain.scopes();
        List<RoScopeResponse> scopes = scopeDomains.stream()
                .map(RoScopeResponse::applyDomain)
                .toList();
        return RoRoleResponse.builder()
                .roleId(domain.roleId())
                .roleUuid(domain.roleUuid())
                .roleCode(domain.roleCode())
                .roleName(domain.roleName())
                .isEnabled(domain.isEnabled())
                .scopes(scopes)
                .build();
    }
}
