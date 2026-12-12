package com.minez.iamservice.rolemanagement.reference.rolescopes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;
import java.util.UUID;

interface RoRoleScopeJpaRepository extends JpaRepository<RoRoleScopeJpaEntity, Long> {
    @Modifying
    void deleteAllByRoleUuidAndScopeUuidIn(UUID roleUuid, List<UUID> scopeUuids);

    Boolean existsByRoleUuid(UUID roleUuid);
}
