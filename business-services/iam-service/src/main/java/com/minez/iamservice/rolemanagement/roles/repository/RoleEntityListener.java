package com.minez.iamservice.rolemanagement.roles.repository;

import com.minez.corestarter.utils.StringConvertUtils;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.util.Objects;

class RoleEntityListener {
    @PrePersist
    public void prePersist(RoleJpaEntity entity) {
        Boolean isEnabled = entity.getIsEnabled();
        if(Objects.isNull(isEnabled)) {
            entity.setIsEnabled(true);
        }
        String roleCode = StringConvertUtils.normalizeWhiteSpace(entity.getRoleCode());
        String roleName = StringConvertUtils.normalizeWhiteSpace(entity.getRoleName());
        String search = "%s;%s".formatted(roleCode, roleName);
        entity.setSearch(search);
    }

    @PreUpdate
    public void preUpdate(RoleJpaEntity entity) {
        String roleCode = StringConvertUtils.normalizeWhiteSpace(entity.getRoleCode());
        String roleName = StringConvertUtils.normalizeWhiteSpace(entity.getRoleName());
        String search = "%s;%s".formatted(roleCode, roleName);
        entity.setSearch(search);
    }
}
