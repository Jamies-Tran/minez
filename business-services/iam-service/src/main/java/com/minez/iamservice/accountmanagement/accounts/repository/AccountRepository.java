package com.minez.iamservice.accountmanagement.accounts.repository;

import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountSearch;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountRepository {
    AccountJpaRepository repository;

    public Page<Account> findAll(AccountSearch search, PageRequest pageRequest) {
        Page<AccountRow> find = repository.findAllRow(search, pageRequest);
        return find.map(this::applyRow);
    }

    public Boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    public Boolean existsByUsernameAndAccountUuidNot(String username, UUID accountUuid) {
        return repository.existsByUsernameAndAccountUuidNot(username, accountUuid);
    }

    public Boolean existsByAccountUuid(UUID accountUuid) {
        return repository.existsByAccountUuid(accountUuid);
    }

    public Account save(Account account) {
        AccountJpaEntity entity = new AccountJpaEntity();
        entity.applyDomain(account);
        AccountJpaEntity saved = repository.save(entity);
        return saved.convertDomain();
    }

    public Optional<Account> update(UUID accountUuid, Account account) {
        Optional<AccountJpaEntity> find = repository.findByAccountUuid(accountUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        AccountJpaEntity entity = find.get();
        entity.applyDomain(account);
        AccountJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public String findPasswordByAccountUuid(UUID accountUuid) {
        return repository.findPasswordByUserUuid(accountUuid);
    }

    public Optional<Account> updatePassword(UUID accountUuid, String newPassword) {
        Optional<AccountJpaEntity> find = repository.findByAccountUuid(accountUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        AccountJpaEntity entity = find.get();
        entity.updatePassword(newPassword);
        AccountJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Account> disable(UUID accountUuid) {
        Optional<AccountJpaEntity> find = repository.findByAccountUuid(accountUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        AccountJpaEntity entity = find.get();
        entity.disable();
        AccountJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Account> enable(UUID accountUuid) {
        Optional<AccountJpaEntity> find = repository.findByAccountUuid(accountUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        AccountJpaEntity entity = find.get();
        entity.disable();
        AccountJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    private Account applyRow(AccountRow row) {
        return Account.builder()
                .accountId(row.getAccountId())
                .userUuid(row.getUserUuid())
                .accountUuid(row.getAccountUuid())
                .username(row.getUsername())
                .firstName(row.getFirstName())
                .lastName(row.getLastName())
                .isEnabled(row.getIsEnabled())
                .createdBy(row.getCreatedBy())
                .createdAt(row.getCreatedAt())
                .updatedBy(row.getUpdatedBy())
                .updatedAt(row.getUpdatedAt())
                .build();
    }
}
