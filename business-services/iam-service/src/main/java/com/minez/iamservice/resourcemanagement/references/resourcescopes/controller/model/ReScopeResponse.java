package com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model;

import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import lombok.Builder;

import java.util.UUID;

@Builder
public record ReScopeResponse(
        Long scopeId,
        UUID scopeUuid,
        String scopeCode,
        String scopeName
) {
    public static ReScopeResponse applyDomain(ReScope domain) {
        return ReScopeResponse.builder()
                .scopeId(domain.scopeId())
                .scopeUuid(domain.scopeUuid())
                .scopeCode(domain.scopeCode())
                .scopeName(domain.scopeName())
                .build();
    }
}
