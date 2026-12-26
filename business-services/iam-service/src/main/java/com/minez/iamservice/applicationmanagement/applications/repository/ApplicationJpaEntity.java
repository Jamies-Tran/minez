package com.minez.iamservice.applicationmanagement.applications.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;

import java.sql.Types;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "Application")
@EntityListeners(ApplicationEntityListener.class)
@Table(name = "applications")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ApplicationJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long applicationId;

    @Column(name = "application_uuid", nullable = false, unique = true, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    UUID applicationUuid;

    @Column(name = "application_name", nullable = false, unique = true)
    String applicationName;

    @Column(name = "avatar_url")
    String avatarUrl;

    @Column(name = "base_url", nullable = false, unique = true)
    String baseUrl;

    @Column(name = "login_url", nullable = false)
    String loginUrl;

    @Column(name = "logout_url", nullable = false)
    String logoutUrl;

    @Column(name = "description")
    String description;

    @Column(name = "is_enabled", nullable = false)
    Boolean isEnabled;

    @Column(name = "search", nullable = false)
    String search;

    public void applyDomain(Application domain) {
        Boolean isEnabled = domain.isEnabled();
        this.setApplicationName(domain.applicationName());
        this.setAvatarUrl(domain.avatarUrl());
        this.setBaseUrl(domain.baseUrl());
        this.setLoginUrl(domain.loginUrl());
        this.setLogoutUrl(domain.logoutUrl());
        this.setDescription(domain.description());
        if(Objects.nonNull(isEnabled)) {
            this.setIsEnabled(isEnabled);
        }
    }

    public Application convertDomain() {
        return Application.builder()
                .applicationId(this.getApplicationId())
                .applicationUuid(this.getApplicationUuid())
                .applicationName(this.getApplicationName())
                .avatarUrl(this.getAvatarUrl())
                .baseUrl(this.getBaseUrl())
                .loginUrl(this.getLoginUrl())
                .logoutUrl(this.getLogoutUrl())
                .description(this.getDescription())
                .isEnabled(this.getIsEnabled())
                .createdBy(this.getCreatedBy())
                .createdAt(this.getCreatedAt())
                .updatedBy(this.getUpdatedBy())
                .updatedAt(this.getUpdatedAt())
                .build();
    }

    public void enable() {
        this.setIsEnabled(true);
    }

    public void disable() {
        this.setIsEnabled(false);
    }
}
