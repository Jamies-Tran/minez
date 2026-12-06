package com.minez.iamservice.rolemanagement.roles.controller.model;

import jakarta.validation.constraints.NotBlank;

public record RoleUpdateRequest(
        @NotBlank(message = "roleCode must not be null")
        String roleCode,
        @NotBlank(message = "roleName must not be null")
        String roleName
) {
}
