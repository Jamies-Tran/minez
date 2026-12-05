package com.minez.iamservice.permissionmanagement.permissions.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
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
@Entity(name = "Permission")
@EntityListeners(PermissionEntityListener.class)
@Table(name = "permissions")
@FieldDefaults(level = AccessLevel.PRIVATE)
class PermissionJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long permissionId;

    @Column(name = "permission_uuid", nullable = false, unique = true, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    UUID permissionUuid;

    @Column(name = "scope_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;

    @Column(name = "permission_code", nullable = false, unique = true)
    String permissionCode;

    @Column(name = "permission_name", nullable = false)
    String permissionName;

    @Column(name = "is_enabled", nullable = false)
    Boolean isEnabled;

    @Column(name = "search", nullable = false)
    String search;

    public void applyDomain(Permission domain) {
        this.setPermissionUuid(domain.permissionUuid());
        this.setScopeUuid(domain.scopeUuid());
        this.setPermissionCode(domain.permissionCode());
        this.setPermissionName(domain.permissionName());
        Boolean isEnabled = domain.isEnabled();
        if(Objects.nonNull(isEnabled)) {
            this.setIsEnabled(domain.isEnabled());
        }
    }

    public Permission convertDomain() {
        return Permission.builder()
                .permissionId(this.getPermissionId())
                .permissionUuid(this.getPermissionUuid())
                .scopeUuid(this.getScopeUuid())
                .permissionCode(this.getPermissionCode())
                .permissionName(this.getPermissionName())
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
