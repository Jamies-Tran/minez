package com.minez.iamservice.permissionmanagement.permissions.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class PermissionException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case DUPLICATED -> new ApplicationException(ExceptionCode.PERMISSION_DUPLICATE, ExceptionCode.PERMISSION_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
            case NOT_FOUND -> new ApplicationException(ExceptionCode.PERMISSION_NOT_FOUND, ExceptionCode.PERMISSION_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case SCOPE_NOT_VALID -> new ApplicationException(ExceptionCode.SCOPE_NOT_VALID, ExceptionCode.SCOPE_NOT_VALID.getMessage(), HttpStatus.NOT_FOUND);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        PERMISSION_NOT_FOUND("PER_001", "Permission not found"),
        PERMISSION_DUPLICATE("PER_002", "Permission already exists"),
        SCOPE_NOT_VALID("PER_003", "Scope not valid"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        DUPLICATED,
        NOT_FOUND,
        SCOPE_NOT_VALID
    }
}
