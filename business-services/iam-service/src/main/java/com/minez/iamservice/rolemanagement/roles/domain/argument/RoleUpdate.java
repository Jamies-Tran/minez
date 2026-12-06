package com.minez.iamservice.rolemanagement.roles.domain.argument;

import com.minez.iamservice.rolemanagement.roles.controller.model.RoleUpdateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record RoleUpdate(
        @NonNull
        UUID roleUuid,
        @NonNull
        String roleCode,
        @NonNull
        String roleName
) {
    public static RoleUpdate applyRequest(UUID roleUuid, RoleUpdateRequest request) {
        return RoleUpdate.builder()
                .roleUuid(roleUuid)
                .roleCode(request.roleCode())
                .roleName(request.roleName())
                .build();
    }
}
