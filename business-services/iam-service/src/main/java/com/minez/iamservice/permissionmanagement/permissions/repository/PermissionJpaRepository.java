package com.minez.iamservice.permissionmanagement.permissions.repository;

import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

interface PermissionJpaRepository extends JpaRepository<PermissionJpaEntity, Long> {
    Boolean existsByPermissionCode(String permissionCode);

    Boolean existsByPermissionUuid(UUID permissionUuid);

    Optional<PermissionJpaEntity> findByPermissionUuid(UUID permissionUuid);

    @Query("""
        SELECT p
        FROM Permission p
        WHERE (:#{#search.scopeUuidEmpty()} = TRUE
                OR p.scopeUuid = :#{#search.scopeUuid()})
        AND (:#{#search.searchEmpty()} = TRUE
                OR p.search LIKE %:#{#search.search()}%)
        AND (:#{#search.permissionCodesEmpty()} = TRUE
                OR p.permissionCode IN :#{#search.permissionCodes()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR p.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        AND (:#{#search.isEnabledEmpty()} = TRUE
                OR p.isEnabled = :#{#search.isEnabled()})
        """)
    Page<PermissionJpaEntity> findAll(PermissionSearch search, Pageable pageable);

    @Modifying
    void deleteByPermissionUuid(UUID permissionUuid);
}
