package com.minez.iamservice.usermanagement.users.controller.models;

import jakarta.validation.constraints.NotBlank;

public record UserUpdateRequest(
        @NotBlank(message = "firstName must not be null")
        String firstName,

        @NotBlank(message = "lastName must not be null")
        String lastName,

        String address,

        @NotBlank(message = "phone must not be null")
        String phone,

        @NotBlank(message = "email must not be null")
        String email
) {
}
