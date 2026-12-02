package com.minez.iamservice.resourcemanagement.references.resourcescopes.domain;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record ReResourceScope(
        Long resourceScopeId,
        UUID resourceUuid,
        UUID scopeUuid,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
}
