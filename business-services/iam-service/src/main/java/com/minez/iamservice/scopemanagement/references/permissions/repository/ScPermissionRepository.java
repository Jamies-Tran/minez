package com.minez.iamservice.scopemanagement.references.permissions.repository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ScPermissionRepository {
    ScPermissionJpaRepository repository;

    public Boolean existsByScopeUuid(UUID scopeUuid) {
        return repository.existsByScopeUuid(scopeUuid);
    }
}
