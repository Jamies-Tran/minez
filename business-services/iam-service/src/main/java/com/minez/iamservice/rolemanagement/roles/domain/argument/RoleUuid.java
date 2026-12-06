package com.minez.iamservice.rolemanagement.roles.domain.argument;

import lombok.NonNull;

import java.util.UUID;

public record RoleUuid(
        @NonNull
        UUID roleUuid
) {
}
