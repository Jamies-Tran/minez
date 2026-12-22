package com.minez.iamservice.usermanagement.users.controller.models;

import com.minez.iamservice.usermanagement.users.domain.Account;
import com.minez.iamservice.usermanagement.users.domain.User;
import lombok.Builder;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
public record UserResponse(
        Long userId,
        UUID userUuid,
        String firstName,
        String lastName,
        String address,
        String phone,
        String email,
        Boolean isEnabled,
        List<AccountResponse> accounts,
        String createdBy,
        LocalDateTime createdAt,
        String updatedBy,
        LocalDateTime updatedAt
) {
    public static UserResponse applyDomain(User domain) {
        List<AccountResponse> accounts;
        List<Account> domainAccounts = domain.accounts();
        if(CollectionUtils.isEmpty(domainAccounts)){
            accounts = List.of();
        } else {
            accounts = domainAccounts.stream()
                    .map(AccountResponse::applyDomain)
                    .toList();
        }
        return UserResponse.builder()
                .userId(domain.userId())
                .userUuid(domain.userUuid())
                .firstName(domain.firstName())
                .lastName(domain.lastName())
                .address(domain.address())
                .phone(domain.phone())
                .email(domain.email())
                .isEnabled(domain.isEnabled())
                .accounts(accounts)
                .createdBy(domain.createdBy())
                .createdAt(domain.createdAt())
                .updatedBy(domain.updatedBy())
                .updatedAt(domain.updatedAt())
                .build();
    }
}
