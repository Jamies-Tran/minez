package com.minez.iamservice.usermanagement.users.domain.argument;

import com.minez.iamservice.usermanagement.users.controller.models.UserCreateRequest;
import lombok.Builder;
import lombok.NonNull;
import org.springframework.security.crypto.password.PasswordEncoder;

@Builder
public record UserCreate(
        @NonNull
        String username,
        @NonNull
        String password,
        @NonNull
        String firstName,
        @NonNull
        String lastName,
        String address,
        @NonNull
        String email,
        @NonNull
        String phone
) {
        public static UserCreate applyRequest(UserCreateRequest request) {
                return UserCreate.builder()
                        .username(request.username())
                        .password(request.password())
                        .firstName(request.firstName())
                        .lastName(request.lastName())
                        .address(request.address())
                        .email(request.email())
                        .phone(request.phone())
                        .build();
        }
}
