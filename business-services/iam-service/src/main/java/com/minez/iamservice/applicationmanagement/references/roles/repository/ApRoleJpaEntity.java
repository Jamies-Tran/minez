package com.minez.iamservice.applicationmanagement.references.roles.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.applicationmanagement.references.roles.domain.ApRole;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "ApRole")
@Table(name = "roles")
@FieldDefaults(level = AccessLevel.PRIVATE)
class ApRoleJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long roleId;

    @Column(name = "application_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID applicationUuid;

    @Column(name = "role_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID roleUuid;

    public ApRole convertDomain() {
        return ApRole.builder()
                .roleId(this.roleId)
                .applicationUuid(this.applicationUuid)
                .roleUuid(this.roleUuid)
                .build();
    }
}
