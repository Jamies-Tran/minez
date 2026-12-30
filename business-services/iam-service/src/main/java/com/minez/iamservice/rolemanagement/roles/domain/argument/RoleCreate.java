package com.minez.iamservice.rolemanagement.roles.domain.argument;

import com.minez.iamservice.rolemanagement.roles.controller.model.RoleCreateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record RoleCreate(
        @NonNull
        UUID applicationUuid,
        @NonNull
        String roleCode,
        @NonNull
        String roleName,
        Boolean isEnabled
) {
    public static RoleCreate applyRequest(RoleCreateRequest request) {
        return RoleCreate.builder()
                .applicationUuid(request.applicationUuid())
                .roleCode(request.roleCode())
                .roleName(request.roleName())
                .isEnabled(request.isEnabled())
                .build();
    }
}
