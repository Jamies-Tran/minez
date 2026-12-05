package com.minez.iamservice.permissionmanagement.permissions.repository;

import com.minez.corestarter.utils.StringConvertUtils;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.util.Objects;

class PermissionEntityListener {
    @PrePersist
    public void PrePersist(PermissionJpaEntity entity) {
        Boolean isEnabled = entity.getIsEnabled();
        if(Objects.isNull(isEnabled)) {
            entity.setIsEnabled(true);
        }
        String permissionCode = StringConvertUtils.normalizeWhiteSpace(entity.getPermissionCode());
        String permissionName = StringConvertUtils.normalizeWhiteSpace(entity.getPermissionName());
        String search = "%s;%s".formatted(permissionCode, permissionName);
        entity.setSearch(search);
    }

    @PreUpdate
    public void PreUpdate(PermissionJpaEntity entity) {
        String permissionCode = StringConvertUtils.normalizeWhiteSpace(entity.getPermissionCode());
        String permissionName = StringConvertUtils.normalizeWhiteSpace(entity.getPermissionName());
        String search = "%s;%s".formatted(permissionCode, permissionName);
        entity.setSearch(search);
    }
}
