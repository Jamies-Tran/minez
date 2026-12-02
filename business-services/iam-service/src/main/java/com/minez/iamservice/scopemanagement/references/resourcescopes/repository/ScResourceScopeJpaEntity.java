package com.minez.iamservice.scopemanagement.references.resourcescopes.repository;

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
@Entity(name = "ScResourceScope")
@Table(name = "resource_scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ScResourceScopeJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long resourceScopeId;

    @Column(name = "scope_uuid", updatable = false, insertable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;
}
