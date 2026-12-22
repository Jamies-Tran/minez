package com.minez.iamservice.accountmanagement.accounts.controller.model;

import com.minez.iamservice.accountmanagement.accounts.controller.validate.ValidatePassword;
import jakarta.validation.constraints.NotBlank;

@ValidatePassword
public record AccountChangePasswordRequest(
        @NotBlank(message = "oldPassword must not be null")
        String oldPassword,

        @NotBlank(message = "newPassword must not be null")
        String newPassword,

        @NotBlank(message = "rePassword must not be null")
        String rePassword
) {
}
