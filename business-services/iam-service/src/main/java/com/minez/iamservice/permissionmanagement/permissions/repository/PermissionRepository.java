package com.minez.iamservice.permissionmanagement.permissions.repository;

import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionSearch;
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
public class PermissionRepository {
    PermissionJpaRepository repository;

    public Boolean existByPermissionCode(String permissionCode) {
        return repository.existsByPermissionCode(permissionCode);
    }

    public Boolean existByPermissionUuid(UUID permissionUuid) {
        return repository.existsByPermissionUuid(permissionUuid);
    }

    public Permission save(Permission permission) {
        PermissionJpaEntity entity = new PermissionJpaEntity();
        entity.applyDomain(permission);
        PermissionJpaEntity saved = repository.save(entity);
        return saved.convertDomain();
    }

    public Page<Permission> findAll(PermissionSearch search, PageRequest pageRequest) {
        return repository.findAll(search, pageRequest)
                .map(PermissionJpaEntity::convertDomain);
    }

    public Optional<Permission> findByPermissionUuid(UUID permissionUuid) {
        return repository.findByPermissionUuid(permissionUuid)
                .map(PermissionJpaEntity::convertDomain);
    }

    public Optional<Permission> update(UUID permissionUuid, Permission permission) {
        Optional<PermissionJpaEntity> find = repository.findByPermissionUuid(permissionUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        PermissionJpaEntity entity = find.get();
        entity.applyDomain(permission);
        PermissionJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Permission> enable(UUID permissionUuid) {
        Optional<PermissionJpaEntity> find = repository.findByPermissionUuid(permissionUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        PermissionJpaEntity entity = find.get();
        entity.enable();
        PermissionJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Permission> disable(UUID permissionUuid) {
        Optional<PermissionJpaEntity> find = repository.findByPermissionUuid(permissionUuid);
        if(find.isEmpty()) {
            return Optional.empty();
        }
        PermissionJpaEntity entity = find.get();
        entity.disable();
        PermissionJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public void delete(UUID permissionUuid) {
        repository.deleteByPermissionUuid(permissionUuid);
    }
}
