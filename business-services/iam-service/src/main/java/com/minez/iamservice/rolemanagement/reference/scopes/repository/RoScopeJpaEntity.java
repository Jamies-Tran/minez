package com.minez.iamservice.rolemanagement.reference.scopes.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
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
@Entity(name = "RoScope")
@Table(name = "scopes")
@FieldDefaults(level = AccessLevel.PRIVATE)
class RoScopeJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long scopeId;

    @Column(name = "scope_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID scopeUuid;

    @Column(name = "scope_code", insertable = false, updatable = false)
    String scopeCode;

    @Column(name = "scope_name", insertable = false, updatable = false)
    String scopeName;

    @Column(name = "is_enabled", insertable = false, updatable = false)
    Boolean isEnabled;

    @Column(name = "search",  insertable = false, updatable = false)
    String search;

    public RoScope convertDomain() {
        return RoScope.builder()
                .scopeId(this.scopeId)
                .scopeUuid(this.scopeUuid)
                .scopeCode(this.scopeCode)
                .scopeName(this.scopeName)
                .build();
    }
}
