package com.minez.iamservice.scopemanagement.references.permissions.repository;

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
@Entity(name = "ScPermission")
@Table(name = "permissions")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ScPermissionJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long permissionId;

    @Column(name = "scope_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;
}
