package com.minez.iamservice.accountmanagement.accounts.repository;

import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

interface AccountJpaRepository extends JpaRepository<AccountJpaEntity, Long> {
    Boolean existsByUsername(String username);

    Boolean existsByAccountUuid(UUID accountUuid);

    Boolean existsByUsernameAndAccountUuidNot(String username, UUID accountUuid);

    Optional<AccountJpaEntity> findByAccountUuid(UUID accountUuid);

    @Query("""
        SELECT a.password
        FROM Account a
        WHERE a.accountUuid = :accountUuid
        """)
    String findPasswordByUserUuid(UUID accountUuid);

    @Query("""
        SELECT 
                a.accountId AS accountId,
                a.userUuid AS userUuid,
                a.accountUuid AS accountUuid,
                a.username AS username,
                u.firstName AS firstName,
                u.lastName AS lastName,
                a.isEnabled AS isEnabled,
                a.createdBy AS createdBy,
                a.createdAt AS createdAt,
                a.updatedBy AS updatedBy
        FROM Account  a
        INNER JOIN User u ON a.userUuid = u.userUuid
        WHERE (:#{#search.searchEmpty()} = TRUE
                OR a.search LIKE :#{#search.search()})
        AND (:#{#search.userUuidsEmpty()} = TRUE
                OR u.userUuid IN :#{#search.userUuids()})
        AND (:#{#search.isEnabledEmpty()} = TRUE
                OR a.isEnabled = :#{#search.isEnabled()})
        AND (:#{#search.createdAtRangeEmpty()} = TRUE
                OR a.createdAt BETWEEN :#{#search.createdAtRangeBegin()} AND :#{#search.createdAtRangeEnd()})
        """)
    Page<AccountRow> findAllRow(AccountSearch search, Pageable pageable);
}
