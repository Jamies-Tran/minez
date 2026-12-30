package com.minez.iamservice.applicationmanagement.references.roles.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

interface ApRoleJpaRepository extends JpaRepository<ApRoleJpaEntity, Long> {
    List<ApRoleJpaEntity> findAllByApplicationUuid(UUID applicationUuid);
}
