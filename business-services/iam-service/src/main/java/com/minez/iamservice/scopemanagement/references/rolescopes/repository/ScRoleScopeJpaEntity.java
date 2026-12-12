package com.minez.iamservice.scopemanagement.references.rolescopes.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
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
@Entity(name = "ScRoleScope")
@Table(name = "role_scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ScRoleScopeJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long roleScopeId;

    @Column(name = "role_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID roleUuid;

    @Column(name = "scope_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;
}
