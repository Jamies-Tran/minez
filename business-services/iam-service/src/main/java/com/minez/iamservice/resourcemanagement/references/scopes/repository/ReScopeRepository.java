package com.minez.iamservice.resourcemanagement.references.scopes.repository;

import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeSearchInResource;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReScopeRepository {
    ReScopeJpaRepository repository;

    public Boolean existAllByScopeUuidInAndIsEnabledTrue(List<UUID> scopeUuids) {
        List<UUID> existScopeUuids = repository.findAllScopeUuidByScopeUuidInAndIsEnabledTrue(scopeUuids);
        Set<UUID> uniqueScopeUuids = new HashSet<>(existScopeUuids);
        return uniqueScopeUuids.containsAll(scopeUuids);
    }

    public Page<ReScope> findAll(ReScopeSearchInResource search, PageRequest pageRequest) {
        return repository.findAll(search, pageRequest)
                .map(ReScopeJpaEntity::convertDomain);
    }
}
