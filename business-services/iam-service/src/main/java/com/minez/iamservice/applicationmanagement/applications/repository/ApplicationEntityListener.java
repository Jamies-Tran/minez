package com.minez.iamservice.applicationmanagement.applications.repository;

import com.minez.corestarter.utils.StringConvertUtils;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.util.Objects;

class ApplicationEntityListener {
    @PrePersist
    public void prePersist(ApplicationJpaEntity entity) {
        Boolean isEnabled = entity.getIsEnabled();
        if(Objects.isNull(isEnabled)) {
            entity.setIsEnabled(true);
        }
        String applicationName = StringConvertUtils.normalizeWhiteSpace(entity.getApplicationName());
        String baseUrl = StringConvertUtils.normalizeWhiteSpace(entity.getBaseUrl());
        String loginUrl = StringConvertUtils.normalizeWhiteSpace(entity.getLoginUrl());
        String logoutUrl = StringConvertUtils.normalizeWhiteSpace(entity.getLogoutUrl());
        String search = "%s;%s;%s;%s".formatted(applicationName, baseUrl, loginUrl, logoutUrl);
        entity.setSearch(search);
    }

    @PreUpdate
    private void preUpdate(ApplicationJpaEntity entity) {
        String applicationName = StringConvertUtils.normalizeWhiteSpace(entity.getApplicationName());
        String baseUrl = StringConvertUtils.normalizeWhiteSpace(entity.getBaseUrl());
        String loginUrl = StringConvertUtils.normalizeWhiteSpace(entity.getLoginUrl());
        String logoutUrl = StringConvertUtils.normalizeWhiteSpace(entity.getLogoutUrl());
        String search = "%s;%s;%s;%s".formatted(applicationName, baseUrl, loginUrl, logoutUrl);
        entity.setSearch(search);
    }
}
