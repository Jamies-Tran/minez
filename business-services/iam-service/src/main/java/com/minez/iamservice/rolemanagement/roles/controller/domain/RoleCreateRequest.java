package com.minez.iamservice.rolemanagement.roles.controller.domain;

import jakarta.validation.constraints.NotBlank;

public record RoleCreateRequest(
        @NotBlank(message = "roleCode must not be null")
        String roleCode,
        @NotBlank(message = "roleCode must not be null")
        String roleName,
        Boolean isEnabled
) {
}
