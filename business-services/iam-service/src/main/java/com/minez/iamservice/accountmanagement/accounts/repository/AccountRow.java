package com.minez.iamservice.accountmanagement.accounts.repository;

import java.time.LocalDateTime;
import java.util.UUID;

interface AccountRow {
    Long getAccountId();

    UUID getUserUuid();

    UUID getAccountUuid();

    String getUsername();

    Boolean getIsEnabled();

    String getFirstName();

    String getLastName();

    String getCreatedBy();

    LocalDateTime getCreatedAt();

    String getUpdatedBy();

    LocalDateTime getUpdatedAt();
}
