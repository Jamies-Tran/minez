package com.minez.iamservice.applicationmanagement.applications.repository;

import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

interface ApplicationJpaRepository extends JpaRepository<ApplicationJpaEntity, Long> {
    Boolean existsByApplicationName(String applicationName);

    Boolean existsByBaseUrl(String baseUrl);

    Boolean existsByApplicationUuid(UUID applicationUuid);

    Optional<ApplicationJpaEntity> findByApplicationUuid(UUID applicationUuid);

    Boolean existsByApplicationNameAndApplicationUuidNot(String applicationName, UUID applicationUuid);

    Boolean existsByBaseUrlAndApplicationUuidNot(String baseUrl, UUID applicationUuid);

    @Modifying
    void deleteByApplicationUuid(UUID applicationUuid);

    @Query("""
        SELECT a
        FROM Application a
        WHERE (:#{#search.searchEmpty()} = TRUE
                OR a.search LIKE %:#{#search.search()}%)
        AND (:#{#search.isEnabledEmpty()} = TRUE
                OR a.isEnabled = :#{#search.isEnabled()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR a.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        """)
    Page<ApplicationJpaEntity> findAll(ApplicationSearch search, Pageable pageable);
}
