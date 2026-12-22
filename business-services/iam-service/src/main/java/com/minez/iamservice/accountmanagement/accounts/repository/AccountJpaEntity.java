package com.minez.iamservice.accountmanagement.accounts.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.util.StringUtils;

import java.sql.Types;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "Account")
@EntityListeners(AccountEntityListener.class)
@Table(name = "accounts")
@FieldDefaults(level = AccessLevel.PRIVATE)
class AccountJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long accountId;

    @Column(name = "user_uuid", nullable = false)
    @JdbcTypeCode(Types.CHAR)
    UUID userUuid;

    @Column(name = "account_uuid", unique = true, nullable = false, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    UUID accountUuid;

    @Column(name = "username", unique = true, nullable = false)
    String username;

    @Column(name = "password", nullable = false)
    String password;

    @Column(name = "is_enabled", nullable = false)
    Boolean isEnabled;

    @Column(name = "search", nullable = false)
    String search;

    public void applyDomain(Account domain) {
        String password = domain.password();
        UUID userUuid = domain.userUuid();
        if(Objects.nonNull(userUuid)) {
            this.setUserUuid(domain.userUuid());
        }
        if(StringUtils.hasText(password)) {
            this.setPassword(domain.password());
        }
        this.setUsername(domain.username());
    }

    public void updatePassword(String newPassword) {
        this.setPassword(newPassword);
    }

    public void disable() {
        this.setIsEnabled(false);
    }

    public void enable() {
        this.setIsEnabled(true);
    }

    public Account convertDomain() {
        return Account.builder()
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
