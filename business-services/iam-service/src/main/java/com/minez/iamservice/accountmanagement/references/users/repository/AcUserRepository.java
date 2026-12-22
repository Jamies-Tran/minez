package com.minez.iamservice.accountmanagement.references.users.repository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AcUserRepository {
    AcUserJpaRepository repository;

    public Boolean existsByUserUuid(UUID userUuid) {
        return repository.existsByUserUuidAndIsEnabledTrue(userUuid);
    }

    public Boolean existsByAccountUuidAndIsEnabledTrue(UUID accountUuid) {
        return repository.existsByAccountUuidAndIsEnabledTrue(accountUuid);
    }
}
