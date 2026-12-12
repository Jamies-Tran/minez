package com.minez.iamservice.rolemanagement.reference.rolescopes.repository;

import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRoleScope;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoRoleScopeRepository {
    RoRoleScopeJpaRepository repository;

    public void saveAll(List<RoRoleScope> roleScopes) {
        List<RoRoleScopeJpaEntity> entityList = roleScopes.stream()
                .map(domain -> {
                    RoRoleScopeJpaEntity entity = new RoRoleScopeJpaEntity();
                    entity.applyDomain(domain);
                    return entity;
                })
                .toList();
        repository.saveAll(entityList);
    }

    public void deleteAll(UUID roleUuid, List<UUID> scopeUuids) {
        repository.deleteAllByRoleUuidAndScopeUuidIn(roleUuid, scopeUuids);
    }

    public Boolean existsByRoleUuid(UUID roleUuid) {
        return repository.existsByRoleUuid(roleUuid);
    }
}
