package com.minez.iamservice.scopemanagement.references.resourcescopes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface ScResourceScopeJpaRepository extends JpaRepository<ScResourceScopeJpaEntity, Long> {
    Boolean existsByScopeUuid(UUID scopeUuid);
}
