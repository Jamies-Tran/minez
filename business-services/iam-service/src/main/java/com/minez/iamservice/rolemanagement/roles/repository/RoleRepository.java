package com.minez.iamservice.rolemanagement.roles.repository;

import com.minez.iamservice.rolemanagement.roles.domain.Role;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleRepository {
    RoleJpaRepository repository;

    public Boolean existsByRoleCode(String roleCode) {
        return repository.existsByRoleCode(roleCode);
    }

    public Role save(Role role) {
        RoleJpaEntity entity = new RoleJpaEntity();
        entity.applyDomain(role);
        RoleJpaEntity saved = repository.save(entity);
        return saved.convertDomain();
    }
}
