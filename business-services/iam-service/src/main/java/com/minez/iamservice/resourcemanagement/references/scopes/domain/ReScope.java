package com.minez.iamservice.resourcemanagement.references.scopes.domain;

import lombok.Builder;

import java.util.UUID;

@Builder
public record ReScope(
        Long scopeId,
        UUID scopeUuid,
        String scopeCode,
        String scopeName
) {
}
