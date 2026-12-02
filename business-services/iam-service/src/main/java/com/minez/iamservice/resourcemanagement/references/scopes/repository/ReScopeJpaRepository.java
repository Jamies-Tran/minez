package com.minez.iamservice.resourcemanagement.references.scopes.repository;

import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeSearchInResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

interface ReScopeJpaRepository extends JpaRepository<ReScopeJpaEntity, Long> {
    @Query("""
        SELECT s.scopeUuid
        FROM ReScope s
        WHERE s.scopeUuid IN :scopeUuids
                AND s.isEnabled = TRUE
        """)
    List<UUID> findAllScopeUuidByScopeUuidInAndIsEnabledTrue(List<UUID> scopeUuids);

    @Query("""
        SELECT s
        FROM ReResourceScope rs
        INNER JOIN ReScope s ON s.scopeUuid = rs.scopeUuid
        WHERE rs.resourceUuid = :#{#search.resourceUuid()}
        AND (:#{#search.searchEmpty()} = TRUE
                OR s.search LIKE %:#{#search.search()}%)
        AND (:#{#search.scopeCodesEmpty()} = TRUE
                OR s.scopeCode IN :#{#search.scopeCodes()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR s.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        """)
    Page<ReScopeJpaEntity> findAll(ReScopeSearchInResource search, Pageable pageable);
}
