package com.minez.iamservice.permissionmanagement.permissions.controller.model;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PermissionCreateRequest(
        @NotNull(message = "scopeUuid must not be null")
        UUID scopeUuid,

        @NotNull(message = "permissionCode must not be null")
        String permissionCode,

        @NotNull(message = "permissionName must not be null")
        String permissionName,

        Boolean isEnabled
) {
}
