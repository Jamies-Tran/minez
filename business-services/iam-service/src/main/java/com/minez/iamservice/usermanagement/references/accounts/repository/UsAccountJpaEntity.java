package com.minez.iamservice.usermanagement.references.accounts.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;

import java.sql.Types;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "UsAccount")
@EntityListeners(UsAccountEntityListener.class)
@Table(name = "accounts")
@FieldDefaults(level = AccessLevel.PRIVATE)
class UsAccountJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long accountId;

    @Column(name = "account_uuid", nullable = false, unique = true, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    UUID accountUuid;

    @Column(name = "user_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID userUuid;

    @Column(name = "username", nullable = false, unique = true)
    String username;

    @Column(name = "password", nullable = false)
    String password;

    @Column(name = "is_enabled", nullable = false)
    Boolean isEnabled;

    @Column(name = "search", nullable = false)
    String search;

    public void applyDomain(UsAccount domain) {
        this.setUserUuid(domain.userUuid());
        this.setUsername(domain.username());
        this.setPassword(domain.password());
    }

    public void disable() {
        this.setIsEnabled(false);
    }

    public void enable() {
        this.setIsEnabled(true);
    }

    public UsAccount convertDomain() {
        return UsAccount.builder()
                .accountId(this.getAccountId())
                .accountUuid(this.getAccountUuid())
                .userUuid(this.getUserUuid())
                .username(this.getUsername())
                .password(this.getPassword())
                .isEnabled(this.getIsEnabled())
                .createdBy(this.getCreatedBy())
                .createdAt(this.getCreatedAt())
                .updatedBy(this.getUpdatedBy())
                .updatedAt(this.getUpdatedAt())
                .build();
    }
}
