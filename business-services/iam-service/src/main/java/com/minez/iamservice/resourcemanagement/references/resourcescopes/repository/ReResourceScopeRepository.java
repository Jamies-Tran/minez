package com.minez.iamservice.resourcemanagement.references.resourcescopes.repository;

import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResourceScope;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReResourceScopeRepository {
    ReResourceScopeJpaRepository repository;

    public void saveAll(List<ReResourceScope> resourceScopes) {
        List<ReResourceScopeJpaEntity> entity = resourceScopes.stream()
                .map(r -> {
                    ReResourceScopeJpaEntity e = new ReResourceScopeJpaEntity();
                    e.applyDomain(r);
                    return e;
                })
                .toList();
        repository.saveAll(entity);
    }

    public Boolean existsByResourceUuidAndScopeUuidIn(UUID resourceUuid, List<UUID> scopeUuids) {
        return repository.existsByResourceUuidAndScopeUuidIn(resourceUuid, scopeUuids);
    }

    public Boolean existsByResourceUuid(UUID resourceUuid) {
        return repository.existsByResourceUuid(resourceUuid);
    }

    public void deleteAllByResourceUuidAndScopeUuidIn(UUID resourceUuid, List<UUID> scopeUuids) {
        repository.deleteAllByResourceUuidAndScopeUuidIn(resourceUuid, scopeUuids);
    }
}
