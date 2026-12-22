package com.minez.iamservice.usermanagement.users.repository;

import com.minez.corestarter.utils.StringConvertUtils;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.util.Objects;

class UserEntityListener {
    @PrePersist
    public void prePersist(UserJpaEntity entity) {
        Boolean isEnabled = entity.getIsEnabled();
        if(Objects.isNull(isEnabled)) {
            entity.setIsEnabled(true);
        }
        String firstName = StringConvertUtils.normalizeWhiteSpace(entity.getFirstName());
        String lastName = StringConvertUtils.normalizeWhiteSpace(entity.getLastName());
        String address = StringConvertUtils.normalizeWhiteSpace(entity.getAddress());
        String email = StringConvertUtils.normalizeWhiteSpace(entity.getEmail());
        String phone = StringConvertUtils.normalizeWhiteSpace(entity.getPhone());
        String search = "%s;%s;%s;%s;%s".formatted(firstName, lastName, address, email, phone);
        entity.setSearch(search);
    }

    @PreUpdate
    private void preUpdate(UserJpaEntity entity) {
        String firstName = StringConvertUtils.normalizeWhiteSpace(entity.getFirstName());
        String lastName = StringConvertUtils.normalizeWhiteSpace(entity.getLastName());
        String address = StringConvertUtils.normalizeWhiteSpace(entity.getAddress());
        String email = StringConvertUtils.normalizeWhiteSpace(entity.getEmail());
        String phone = StringConvertUtils.normalizeWhiteSpace(entity.getPhone());
        String search = "%s;%s;%s;%s;%s".formatted(firstName, lastName, address, email, phone);
        entity.setSearch(search);
    }
}
