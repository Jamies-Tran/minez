package com.minez.iamservice.usermanagement.users.repository;

import com.minez.iamservice.usermanagement.users.domain.argument.UserSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

interface UserJpaRepository extends JpaRepository<UserJpaEntity, Long> {
    Boolean existsByPhone(String phone);

    Boolean existsByEmail(String email);

    Optional<UserJpaEntity> findByUserUuid(UUID userUuid);

    Boolean existsByPhoneAndUserUuidNot(String phone, UUID userUuid);

    Boolean existsByEmailAndUserUuidNot(String email, UUID userUuid);

    Boolean existsByUserUuid(UUID userUuid);

    @Query("""
        SELECT u
        FROM User u
        WHERE (:#{#search.searchEmpty()} = TRUE
                OR u.search LIKE %:#{#search.search()}%)
        AND (:#{#search.isEnabledEmpty()} = TRUE
                OR u.isEnabled = :#{#search.isEnabled()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR u.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        """)
    Page<UserJpaEntity> findAll(UserSearch search, Pageable pageable);
}
