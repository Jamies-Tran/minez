package com.minez.iamservice.accountmanagement.references.users.repository;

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
@Entity(name = "AcUser")
@Table(name = "users")
@FieldDefaults(level = AccessLevel.PRIVATE)
class AcUserJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long userId;

    @Column(name = "user_uuid", insertable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID userUuid;

    @Column(name = "is_enabled", insertable = false, updatable = false)
    Boolean isEnabled;
}
