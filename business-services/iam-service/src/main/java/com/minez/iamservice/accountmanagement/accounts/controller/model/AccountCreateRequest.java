package com.minez.iamservice.accountmanagement.accounts.controller.model;

import jakarta.validation.constraints.NotBlank;

public record AccountCreateRequest(
        @NotBlank(message = "Username must not be null")
        String username,

        @NotBlank(message = "Password must not be null")
        String password
) {
}
