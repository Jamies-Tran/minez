package com.minez.iamservice.applicationmanagement.references.roles.repository;

import com.minez.iamservice.applicationmanagement.references.roles.domain.ApRole;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApRoleRepository {
    ApRoleJpaRepository repository;

    public List<ApRole> findAllByApplicationUuid(UUID applicationUuid) {
        List<ApRoleJpaEntity> entityList = repository.findAllByApplicationUuid(applicationUuid);
        return entityList.stream()
                .map(ApRoleJpaEntity::convertDomain)
                .toList();
    }
}
