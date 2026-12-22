package com.minez.iamservice.usermanagement.references.accounts.repository;

import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UsAccountRepository {
    UsAccountJpaRepository repository;

    public Boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    public UsAccount save(UsAccount usAccount) {
        UsAccountJpaEntity entity = new UsAccountJpaEntity();
        entity.applyDomain(usAccount);
        UsAccountJpaEntity saved = repository.save(entity);
        return saved.convertDomain();
    }

    public List<UsAccount> findAllByUserUuid(UUID userUuid) {
        List<UsAccountJpaEntity> entityList = repository.findAllByUserUuid(userUuid);
        return entityList.stream()
                .map(UsAccountJpaEntity::convertDomain)
                .toList();
    }

    public List<UsAccount> disableByUserUuid(UUID userUuid) {
        List<UsAccountJpaEntity> entityList = repository.findAllByUserUuid(userUuid);
        List<UsAccountJpaEntity> disableList = entityList.stream()
                .peek(UsAccountJpaEntity::disable)
                .toList();
        List<UsAccountJpaEntity> saved = repository.saveAll(disableList);
        return saved.stream()
                .map(UsAccountJpaEntity::convertDomain)
                .toList();
    }

    public List<UsAccount> enableByUserUuid(UUID userUuid) {
        List<UsAccountJpaEntity> entityList = repository.findAllByUserUuid(userUuid);
        List<UsAccountJpaEntity> disableList = entityList.stream()
                .peek(UsAccountJpaEntity::enable)
                .toList();
        List<UsAccountJpaEntity> saved = repository.saveAll(disableList);
        return saved.stream()
                .map(UsAccountJpaEntity::convertDomain)
                .toList();
    }
}
