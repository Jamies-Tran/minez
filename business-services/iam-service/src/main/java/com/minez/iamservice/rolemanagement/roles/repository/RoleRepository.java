package com.minez.iamservice.rolemanagement.roles.repository;

import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleSearch;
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
public class RoleRepository {
    RoleJpaRepository repository;

    public Boolean existsByRoleCodeAndApplicationUuid(String roleCode, UUID applicationUuid) {
        return repository.existsByRoleCodeAndApplicationUuid(roleCode,  applicationUuid);
    }

    public Boolean existsByRoleCodeAndApplicationUuidAndRoleUuidNot(String roleCode, UUID applicationUuid,  UUID roleUuid) {
        return repository.existsByRoleCodeAndApplicationUuidAndRoleUuidNot(roleCode,  applicationUuid, roleUuid);
    }

    public Boolean existsByRoleUuid(UUID roleUuid) {
        return repository.existsByRoleUuid(roleUuid);
    }

    public Boolean existsByRoleUuidAndIsEnabledTrue(UUID roleUuid) {
        return repository.existsByRoleUuidAndIsEnabledTrue(roleUuid);
    }

    public Role save(Role role) {
        RoleJpaEntity entity = new RoleJpaEntity();
        entity.applyDomain(role);
        RoleJpaEntity saved = repository.save(entity);
        return saved.convertDomain();
    }

    public Page<Role> findAll(RoleSearch search, PageRequest pageRequest) {
        return repository.findAll(search, pageRequest)
                .map(RoleJpaEntity::convertDomain);
    }

    public Optional<Role> findByRoleUuid(UUID roleUuid) {
        return repository.findByRoleUuid(roleUuid)
                .map(RoleJpaEntity::convertDomain);
    }

    public Optional<Role> update(UUID roleUuid, Role role) {
        Optional<RoleJpaEntity> find = repository.findByRoleUuid(roleUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        RoleJpaEntity entity = find.get();
        entity.applyDomain(role);
        RoleJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Role> enable(UUID roleUuid) {
        Optional<RoleJpaEntity> find = repository.findByRoleUuid(roleUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        RoleJpaEntity entity = find.get();
        entity.enable();
        RoleJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Role> disable(UUID roleUuid) {
        Optional<RoleJpaEntity> find = repository.findByRoleUuid(roleUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        RoleJpaEntity entity = find.get();
        entity.disable();
        RoleJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public void delete(UUID roleUuid) {
        repository.deleteByRoleUuid(roleUuid);
    }
}
