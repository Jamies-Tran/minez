package com.minez.iamservice.resourcemanagement.references.scopes.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "ReScope")
@Table(name = "scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ReScopeJpaEntity extends BaseAuditorEntity {
    @Id
    Long scopeId;

    @Column(name = "scope_uuid", updatable = false, insertable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;

    @Column(name = "scope_code",  updatable = false, insertable = false)
    String scopeCode;

    @Column(name = "scope_name", updatable = false, insertable = false)
    String scopeName;

    @Column(name = "is_enabled", updatable = false, insertable = false)
    Boolean isEnabled;

    @Column(name = "search",  updatable = false, insertable = false)
    String search;

    public ReScope convertDomain() {
        return ReScope.builder()
                .scopeId(this.scopeId)
                .scopeUuid(this.scopeUuid)
                .scopeCode(this.scopeCode)
                .scopeName(this.scopeName)
                .build();
    }
}
