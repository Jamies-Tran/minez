package com.minez.iamservice.applicationmanagement.applications.controller.model;

import jakarta.validation.constraints.NotBlank;

public record ApplicationCreateRequest(
        @NotBlank(message = "applicationName must not be null")
        String applicationName,

        String avatarUrl,

        @NotBlank(message = "baseUrl must not be null")
        String baseUrl,

        @NotBlank(message = "loginUrl must not be null")
        String loginUrl,

        @NotBlank(message = "logoutUrl must not be null")
        String logoutUrl,
        String description,
        Boolean isEnabled
) {
}
