package com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument;

import com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model.ReResourceAddScopeListRequest;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResourceScope;

import java.util.List;
import java.util.UUID;

public record ReResourceAddScopeList(
        UUID resourceUuid,
        List<UUID> scopeUuids
) {
    public static ReResourceAddScopeList applyRequest(UUID resourceUuid, ReResourceAddScopeListRequest request) {
        List<UUID> uniqueScopeUuids = request.scopeUuids()
                .stream()
                .distinct()
                .toList();
        return new ReResourceAddScopeList(resourceUuid, uniqueScopeUuids);
    }

    public List<ReResourceScope> createList() {
        return scopeUuids.stream()
                .map(scopeUuid -> ReResourceScope.builder()
                        .resourceUuid(resourceUuid)
                        .scopeUuid(scopeUuid)
                        .build())
                .toList();
    }
}
