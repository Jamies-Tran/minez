package com.minez.iamservice.rolemanagement.roles.domain.argument;

import com.minez.iamservice.rolemanagement.roles.controller.domain.RoleCreateRequest;
import lombok.Builder;
import lombok.NonNull;

@Builder
public record RoleCreate(
        @NonNull
        String roleCode,
        @NonNull
        String roleName,
        Boolean isEnabled
) {
    public static RoleCreate applyRequest(RoleCreateRequest request) {
        return RoleCreate.builder()
                .roleCode(request.roleCode())
                .roleName(request.roleName())
                .isEnabled(request.isEnabled())
                .build();
    }
}
