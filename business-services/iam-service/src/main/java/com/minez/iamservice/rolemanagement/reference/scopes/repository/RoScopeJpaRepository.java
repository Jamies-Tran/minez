package com.minez.iamservice.rolemanagement.reference.scopes.repository;

import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoScopeSearchInRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

interface RoScopeJpaRepository extends JpaRepository<RoScopeJpaEntity, Long> {
    @Query("""
        SELECT s.scopeUuid
        FROM RoScope s
        WHERE s.scopeUuid IN :scopeUuids
                AND s.isEnabled = TRUE
        """)
    List<UUID> findAllScopeUuidByScopeUuidInAndIsEnabledTrue(List<UUID> scopeUuids);

    @Query("""
        SELECT s
        FROM RoRoleScope rs
        INNER JOIN RoScope s ON rs.scopeUuid = s.scopeUuid
        WHERE rs.roleUuid = :#{#search.roleUuid()}
        AND (:#{#search.searchEmpty()} = TRUE
                OR s.search LIKE %:#{#search.search()}%)
        AND (:#{#search.scopeCodesEmpty()} = TRUE
                OR s.scopeCode IN :#{#search.scopeCodes()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR rs.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        """)
    Page<RoScopeJpaEntity> findAll(RoScopeSearchInRole search, Pageable pageable);
}
