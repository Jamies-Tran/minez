package com.minez.iamservice.usermanagement.users.repository;

import com.minez.iamservice.usermanagement.users.domain.User;
import com.minez.iamservice.usermanagement.users.domain.argument.UserSearch;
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
public class UserRepository {
    UserJpaRepository repository;

    public Boolean existsByPhone(String phone) {
        return repository.existsByPhone(phone);
    }

    public Boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public User save(User user) {
        UserJpaEntity entity = new UserJpaEntity();
        entity.applyDomain(user);
        UserJpaEntity saved = repository.save(entity);
        return saved.convertDomain();
    }

    public Optional<User> update(UUID userUuid, User user) {
        Optional<UserJpaEntity> find = repository.findByUserUuid(userUuid);
        if (find.isEmpty()) {
            return Optional.empty();
        }
        UserJpaEntity entity = find.get();
        entity.applyDomain(user);
        UserJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Page<User> findAll(UserSearch search, PageRequest pageRequest) {
        return repository.findAll(search, pageRequest)
                .map(UserJpaEntity::convertDomain);
    }

    public Optional<User> findByUserUuid(UUID userUuid) {
        return repository.findByUserUuid(userUuid)
                .map(UserJpaEntity::convertDomain);
    }

    public Boolean existsByPhoneAndNotUserUuid(String phone, UUID userUuid) {
        return repository.existsByPhoneAndUserUuidNot(phone, userUuid);
    }

    public Boolean existsByEmailAndNotUserUuid(String email, UUID userUuid) {
        return repository.existsByEmailAndUserUuidNot(email, userUuid);
    }

    public Optional<User> disable(UUID userUuid) {
        Optional<UserJpaEntity> find = repository.findByUserUuid(userUuid);
        if (find.isEmpty()) {
            return Optional.empty();
        }
        UserJpaEntity entity = find.get();
        entity.disable();
        UserJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<User> enable(UUID userUuid) {
        Optional<UserJpaEntity> find = repository.findByUserUuid(userUuid);
        if (find.isEmpty()) {
            return Optional.empty();
        }
        UserJpaEntity entity = find.get();
        entity.enable();
        UserJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }
}
