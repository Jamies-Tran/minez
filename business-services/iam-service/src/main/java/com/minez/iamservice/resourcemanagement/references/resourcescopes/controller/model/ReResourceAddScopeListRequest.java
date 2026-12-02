package com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record ReResourceAddScopeListRequest(
        @NotNull(message = "scopeUuids must not be null")
        @Size(min = 1, message = "scopeUuids must not be empty")
        List<UUID> scopeUuids
) {
}
