package com.minez.iamservice.usermanagement.users.repository;

import com.minez.corestarter.auditor.BaseAuditorEntity;
import com.minez.iamservice.usermanagement.users.domain.User;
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
@Entity(name = "User")
@EntityListeners(UserEntityListener.class)
@Table(name = "users")
@FieldDefaults(level = AccessLevel.PRIVATE)
class UserJpaEntity extends BaseAuditorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long userId;

    @Column(name = "user_uuid", nullable = false, unique = true, updatable = false)
    @JdbcTypeCode(Types.CHAR)
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    UUID userUuid;

    @Column(name = "first_name", nullable = false)
    String firstName;

    @Column(name = "last_name", nullable = false)
    String lastName;

    @Column(name = "address")
    String address;

    @Column(name = "email", nullable = false, unique = true)
    String email;

    @Column(name = "phone", nullable = false, unique = true)
    String phone;

    @Column(name = "is_enabled", nullable = false)
    Boolean isEnabled;

    @Column(name = "search", nullable = false)
    String search;

    public void applyDomain(User domain) {
        this.setFirstName(domain.firstName());
        this.setLastName(domain.lastName());
        this.setAddress(domain.address());
        this.setEmail(domain.email());
        this.setPhone(domain.phone());
    }

    public void disable() {
        this.setIsEnabled(false);
    }

    public void enable() {
        this.setIsEnabled(true);
    }

    public User convertDomain() {
        return User.builder()
                .userId(this.getUserId())
                .userUuid(this.getUserUuid())
                .firstName(this.getFirstName())
                .lastName(this.getLastName())
                .address(this.getAddress())
                .email(this.getEmail())
                .phone(this.getPhone())
                .isEnabled(this.getIsEnabled())
                .createdBy(this.getCreatedBy())
                .createdAt(this.getCreatedAt())
                .updatedBy(this.getUpdatedBy())
                .updatedAt(this.getUpdatedAt())
                .build();
    }
}
