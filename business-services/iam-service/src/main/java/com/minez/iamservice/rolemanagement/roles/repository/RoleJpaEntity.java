package com.minez.iamservice.rolemanagement.roles.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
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
@Entity(name = "Role")
@EntityListeners(RoleEntityListener.class)
@Table(name = "roles")
@FieldDefaults(level = AccessLevel.PRIVATE)
class RoleJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long roleId;

    @Column(name = "role_uuid", unique = true, nullable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    UUID roleUuid;

    @Column(name = "application_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID applicationUuid;

    @Column(name = "role_code", unique = true, nullable = false)
    String roleCode;

    @Column(name = "role_name", nullable = false)
    String roleName;

    @Column(name = "is_enabled", nullable = false)
    Boolean isEnabled;

    @Column(name = "search",  nullable = false)
    String search;

    public void applyDomain(Role domain) {
        this.setApplicationUuid(domain.applicationUuid());
        this.setRoleCode(domain.roleCode());
        this.setRoleName(domain.roleName());
        Boolean isEnabled = domain.isEnabled();
        if(Objects.nonNull(isEnabled)) {
            this.setIsEnabled(isEnabled);
        }
    }

    public Role convertDomain() {
        return Role.builder()
                .roleId(this.getRoleId())
                .roleUuid(this.getRoleUuid())
                .applicationUuid(this.getApplicationUuid())
                .roleCode(this.getRoleCode())
                .roleName(this.getRoleName())
                .isEnabled(this.getIsEnabled())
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
