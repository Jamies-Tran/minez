package com.minez.iamservice.accountmanagement.accounts.controller.model;

import jakarta.validation.constraints.NotBlank;

public record AccountUpdateRequest(
        @NotBlank(message = "username must not be null")
        String username
) {
}
