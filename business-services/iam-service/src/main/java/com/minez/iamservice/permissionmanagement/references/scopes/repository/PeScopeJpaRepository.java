package com.minez.iamservice.permissionmanagement.references.scopes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface PeScopeJpaRepository extends JpaRepository<PeScopeJpaEntity, Long> {
    Boolean existsByScopeUuidAndIsEnabledTrue(UUID scopeUuid);
}
