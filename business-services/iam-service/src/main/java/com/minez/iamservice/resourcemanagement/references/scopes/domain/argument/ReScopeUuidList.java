package com.minez.iamservice.resourcemanagement.references.scopes.domain.argument;

import java.util.List;
import java.util.UUID;

public record ReScopeUuidList(
        List<UUID> scopeUuids
) {
}
