package com.minez.iamservice.resourcemanagement.references.resourcescopes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;
import java.util.UUID;

interface ReResourceScopeJpaRepository extends JpaRepository<ReResourceScopeJpaEntity, Long> {
    Boolean existsByResourceUuidAndScopeUuidIn(UUID resourceUuid, List<UUID> scopeUuidList);

    Boolean existsByResourceUuid(UUID resourceUuid);

    @Modifying
    void deleteAllByResourceUuidAndScopeUuidIn(UUID resourceUuid, List<UUID> scopeUuidList);
}
