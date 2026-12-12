package com.minez.iamservice.rolemanagement.reference.scopes.domain.argument;

import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public record RoScopeUuidList(
        @NonNull
        List<UUID> scopeUuids
) {
}
