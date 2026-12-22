package com.minez.iamservice.usermanagement.references.accounts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

interface UsAccountJpaRepository extends JpaRepository<UsAccountJpaEntity, Long> {
    Boolean existsByUsername(String username);

    List<UsAccountJpaEntity> findAllByUserUuid(UUID userUuid);
}
