package com.minez.iamservice.scopemanagement.references.permissions.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface ScPermissionJpaRepository extends JpaRepository<ScPermissionJpaEntity, Long> {
    Boolean existsByScopeUuid(UUID scopeUuid);
}
