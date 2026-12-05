package com.minez.iamservice.permissionmanagement.references.scopes.repository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PeScopeRepository {
    PeScopeJpaRepository repository;

    public Boolean existsByScopeUuidAndIsEnabledTrue(UUID scopeUuid) {
        return repository.existsByScopeUuidAndIsEnabledTrue(scopeUuid);
    }
}
