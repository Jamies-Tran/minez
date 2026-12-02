package com.minez.iamservice.resourcemanagement.references.resourcescopes.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResourceScope;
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
@Entity(name = "ReResourceScope")
@Table(name = "resource_scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ReResourceScopeJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long resourceScopeId;

    @Column(name = "resource_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID resourceUuid;

    @Column(name = "scope_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;

    public void applyDomain(ReResourceScope domain) {
        this.setResourceUuid(domain.resourceUuid());
        this.setScopeUuid(domain.scopeUuid());
    }
}
