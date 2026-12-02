package com.minez.iamservice.scopemanagement.scopes.controller.model;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record ScopeUpdateRequest(
        @NotBlank(message = "scopeCodes must not be null")
        @Length(max = 100, message = "scopeCodes exceed maximum length")
        String scopeCode,

        @Length(max = 526, message = "scopeName exceed maximum length")
        String scopeName
) {
}
