package com.minez.iamservice.permissionmanagement.references.scopes.repository;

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
@Entity(name = "PeScope")
@Table(name = "scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class PeScopeJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long scopeId;

    @Column(name = "scope_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;

    @Column(name = "is_enabled",  insertable = false, updatable = false)
    Boolean isEnabled;
}
