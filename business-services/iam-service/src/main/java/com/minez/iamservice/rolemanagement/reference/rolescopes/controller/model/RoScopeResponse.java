package com.minez.iamservice.rolemanagement.reference.rolescopes.controller.model;

import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
import lombok.Builder;

import java.util.UUID;

@Builder
public record RoScopeResponse(
        Long scopeId,
        UUID scopeUuid,
        String scopeCode,
        String scopeName
) {
    public static RoScopeResponse applyDomain(RoScope domain) {
        return RoScopeResponse.builder()
                .scopeId(domain.scopeId())
                .scopeUuid(domain.scopeUuid())
                .scopeCode(domain.scopeCode())
                .scopeName(domain.scopeName())
                .build();
    }
}
