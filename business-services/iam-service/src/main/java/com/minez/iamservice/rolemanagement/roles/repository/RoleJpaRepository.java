package com.minez.iamservice.rolemanagement.roles.repository;

import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

interface RoleJpaRepository extends JpaRepository<RoleJpaEntity, Long> {
    Boolean existsByRoleCodeAndApplicationUuid(String roleCode, UUID applicationUuid);

    Boolean existsByRoleCodeAndApplicationUuidAndRoleUuidNot(String roleCode, UUID applicationUuid, UUID roleUuid);

    Boolean existsByRoleUuid(UUID roleUuid);

    Boolean existsByRoleUuidAndIsEnabledTrue(UUID roleUuid);

    Optional<RoleJpaEntity> findByRoleUuid(UUID roleUuid);

    @Modifying
    void deleteByRoleUuid(UUID roleUuid);

    @Query("""
        SELECT r
        FROM Role r
        WHERE (:#{#search.searchEmpty()} = TRUE
                OR r.search LIKE %:#{#search.search()}%)
        AND (:#{#search.roleCodesEmpty()} = TRUE
                OR r.roleCode IN :#{#search.roleCodes()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR r.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        AND (:#{#search.isEnabledEmpty()} = TRUE
                OR r.isEnabled = :#{#search.isEnabled()})
        AND (:#{#search.applicationUuidsEmpty()} = TRUE
                OR r.applicationUuid IN :#{#search.applicationUuids()})
        """)
    Page<RoleJpaEntity> findAll(RoleSearch search, Pageable pageable);
}
