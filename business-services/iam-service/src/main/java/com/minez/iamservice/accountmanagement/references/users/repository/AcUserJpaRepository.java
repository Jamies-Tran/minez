package com.minez.iamservice.accountmanagement.references.users.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

interface AcUserJpaRepository extends JpaRepository<AcUserJpaEntity, Long> {
    Boolean existsByUserUuidAndIsEnabledTrue(UUID userUuid);

    @Query("""
        SELECT COUNT(u) > 0
        FROM Account a
        INNER JOIN AcUser u ON a.userUuid = u.userUuid
        WHERE a.accountUuid = :accountUuid
                AND u.isEnabled = TRUE
        """)
    Boolean existsByAccountUuidAndIsEnabledTrue(UUID accountUuid);
}
