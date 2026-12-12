package com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument;

import lombok.Builder;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

@Builder
public record RoRoleScopeDelete(
        @NonNull
        UUID roleUuid,

        @NonNull
        List<UUID> scopeUuids
) {
    public static RoRoleScopeDelete applyRequest(UUID roleUuid, List<UUID> scopeUuids) {
        return RoRoleScopeDelete.builder()
                .roleUuid(roleUuid)
                .scopeUuids(scopeUuids)
                .build();
    }
}
