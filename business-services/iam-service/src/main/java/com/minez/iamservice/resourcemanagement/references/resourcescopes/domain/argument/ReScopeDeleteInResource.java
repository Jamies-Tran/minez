package com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument;

import com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model.ReScopeUuidListRequest;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public record ReScopeDeleteInResource(
        @NonNull
        UUID resourceUuid,
        @NonNull
        List<UUID> scopeUuids
) {
    public static ReScopeDeleteInResource applyRequest(UUID resourceUuid, ReScopeUuidListRequest request) {
        List<UUID> scopeUuids = request.scopeUuids();
        return new ReScopeDeleteInResource(resourceUuid, scopeUuids);
    }
}
