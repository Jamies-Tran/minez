package com.minez.iamservice.rolemanagement.reference.rolescopes.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRoleScope;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "RoRoleScope")
@Table(name = "role_scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class RoRoleScopeJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long roleScopeId;

    @Column(name = "role_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID roleUuid;

    @Column(name = "scope_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;

    public void applyDomain(RoRoleScope domain) {
        this.setRoleUuid(domain.roleUuid());
        this.setScopeUuid(domain.scopeUuid());
    }
}
