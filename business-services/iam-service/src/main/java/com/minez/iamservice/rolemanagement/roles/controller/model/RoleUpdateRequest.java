package com.minez.iamservice.rolemanagement.roles.controller.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record RoleUpdateRequest(
        @NotNull(message = "applicationUuid must not be null")
        UUID applicationUuid,
        @NotBlank(message = "roleCode must not be null")
        String roleCode,
        @NotBlank(message = "roleName must not be null")
        String roleName
) {
}
