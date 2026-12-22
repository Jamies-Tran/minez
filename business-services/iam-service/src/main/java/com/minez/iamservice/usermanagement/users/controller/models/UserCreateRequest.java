package com.minez.iamservice.usermanagement.users.controller.models;

import jakarta.validation.constraints.NotBlank;

public record UserCreateRequest(
        @NotBlank(message = "Username must not be null")
        String username,

        @NotBlank(message = "Password must not be null")
        String password,

        @NotBlank(message = "FirstName must not be null")
        String firstName,

        @NotBlank(message = "LastName must not be null")
        String lastName,

        String address,

        @NotBlank(message = "Phone must not be null")
        String phone,

        @NotBlank(message = "Email must not be null")
        String email
) {
}
