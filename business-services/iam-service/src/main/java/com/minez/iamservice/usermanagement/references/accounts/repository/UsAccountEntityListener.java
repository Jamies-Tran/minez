package com.minez.iamservice.usermanagement.references.accounts.repository;

import com.minez.corestarter.utils.StringConvertUtils;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
class UsAccountEntityListener {
    PasswordEncoder passwordEncoder;

    @PrePersist
    public void prePersist(UsAccountJpaEntity entity) {
        Boolean isEnabled = entity.getIsEnabled();
        if(Objects.isNull(isEnabled)){
            entity.setIsEnabled(true);
        }
        String password = passwordEncoder.encode(entity.getPassword());
        entity.setPassword(password);
        String username = StringConvertUtils.normalizeWhiteSpace(entity.getUsername());
        String search = username;
        entity.setSearch(search);
    }

    @PreUpdate
    public void preUpdate(UsAccountJpaEntity entity) {
        String password = passwordEncoder.encode(entity.getPassword());
        entity.setPassword(password);
        String username = StringConvertUtils.normalizeWhiteSpace(entity.getUsername());
        String search = username;
        entity.setSearch(search);
    }
}
