package com.minez.iamservice.rolemanagement.reference.scopes.domain;

import lombok.Builder;

import java.util.UUID;

@Builder
public record RoScope(
        Long scopeId,
        UUID scopeUuid,
        String scopeCode,
        String scopeName
) {
}
