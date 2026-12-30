package com.minez.iamservice.applicationmanagement.references.roles.domain;

import lombok.Builder;

import java.util.UUID;

@Builder
public record ApRole(
        Long roleId,
        UUID applicationUuid,
        UUID roleUuid
) {
}
