package com.minez.iamservice.permissionmanagement.permissions.domain.argument;

import com.minez.iamservice.permissionmanagement.permissions.controller.model.PermissionCreateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record PermissionCreate(
        @NonNull
        UUID scopeUuid,
        @NonNull
        String permissionCode,
        @NonNull
        String permissionName,
        Boolean isEnabled
) {
        public static PermissionCreate applyRequest(PermissionCreateRequest request) {
                return PermissionCreate.builder()
                        .scopeUuid(request.scopeUuid())
                        .permissionCode(request.permissionCode())
                        .permissionName(request.permissionName())
                        .isEnabled(request.isEnabled())
                        .build();
        }
}
