package com.minez.iamservice.permissionmanagement.permissions.domain.argument;

import com.minez.iamservice.permissionmanagement.permissions.controller.model.PermissionUpdateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record PermissionUpdate(
        @NonNull
        UUID permissionUuid,
        @NonNull
        UUID scopeUuid,
        @NonNull
        String permissionCode,
        @NonNull
        String permissionName
) {
        public static PermissionUpdate applyRequest(UUID permissionUuid, PermissionUpdateRequest request) {
                return PermissionUpdate.builder()
                        .scopeUuid(request.scopeUuid())
                        .permissionUuid(permissionUuid)
                        .permissionCode(request.permissionCode())
                        .permissionName(request.permissionName())
                        .build();
        }
}
