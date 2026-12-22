package com.minez.iamservice.usermanagement.users.domain.argument;

import com.minez.iamservice.usermanagement.users.controller.models.UserUpdateRequest;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record UserUpdate(
        @NonNull
        UUID userUuid,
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
    public static UserUpdate applyRequest(UUID userUuid, UserUpdateRequest request) {
        return UserUpdate.builder()
                .userUuid(userUuid)
                .firstName(request.firstName())
                .lastName(request.lastName())
                .address(request.address())
                .email(request.email())
                .phone(request.phone())
                .build();
    }
}
