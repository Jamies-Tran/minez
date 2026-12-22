package com.minez.iamservice.usermanagement.users.domain;

import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.users.domain.argument.UserCreate;
import com.minez.iamservice.usermanagement.users.domain.argument.UserUpdate;
import lombok.Builder;
import lombok.With;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
public record User(
        Long userId,
        UUID userUuid,
        String firstName,
        String lastName,
        String address,
        String email,
        String phone,
        Boolean isEnabled,
        @With
        List<Account> accounts,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static User applyCommand(UserCreate command) {
        return User.builder()
                .firstName(command.firstName())
                .lastName(command.lastName())
                .address(command.address())
                .phone(command.phone())
                .email(command.email())
                .build();
    }

    public static User applyCommand(UserUpdate command) {
        return User.builder()
                .firstName(command.firstName())
                .lastName(command.lastName())
                .address(command.address())
                .phone(command.phone())
                .email(command.email())
                .build();
    }

    public User attachAccount(List<UsAccount> usAccount) {
        List<Account> convertAccounts = usAccount.stream()
                .map(Account::convertFrom)
                .toList();
        return this.withAccounts(convertAccounts);
    }
}
