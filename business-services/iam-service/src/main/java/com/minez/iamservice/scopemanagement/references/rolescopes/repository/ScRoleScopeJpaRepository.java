package com.minez.iamservice.scopemanagement.references.rolescopes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface ScRoleScopeJpaRepository extends JpaRepository<ScRoleScopeJpaEntity, Long> {
    Boolean existsByScopeUuid(UUID scopeUuid);
}
