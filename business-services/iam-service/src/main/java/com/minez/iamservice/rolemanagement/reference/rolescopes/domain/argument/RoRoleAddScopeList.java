package com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument;

import com.minez.iamservice.rolemanagement.reference.rolescopes.controller.model.RoScopeUuidListRequest;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRoleScope;
import lombok.Builder;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

@Builder
public record RoRoleAddScopeList(
        @NonNull
        UUID roleUuid,

        @NonNull
        List<UUID> scopeUuids
) {
        public static RoRoleAddScopeList applyRequest(UUID roleUuid, RoScopeUuidListRequest request) {
                List<UUID> scopeUuids = request.scopeUuids();
                return RoRoleAddScopeList.builder()
                        .roleUuid(roleUuid)
                        .scopeUuids(scopeUuids)
                        .build();
        }

        public List<RoRoleScope> createList() {
                return scopeUuids.stream()
                        .map(scopeUuid -> RoRoleScope.builder()
                                .roleUuid(roleUuid)
                                .scopeUuid(scopeUuid)
                                .build())
                        .toList();
        }
}
