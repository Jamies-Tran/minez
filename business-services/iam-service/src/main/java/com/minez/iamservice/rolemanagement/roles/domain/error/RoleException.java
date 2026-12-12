package com.minez.iamservice.rolemanagement.roles.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class RoleException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case DUPLICATED -> new ApplicationException(ExceptionCode.ROLE_DUPLICATE, ExceptionCode.ROLE_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
            case NOT_FOUND -> new ApplicationException(ExceptionCode.ROLE_NOT_FOUND, ExceptionCode.ROLE_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case IN_USE -> new ApplicationException(ExceptionCode.ROLE_IN_USE, ExceptionCode.ROLE_IN_USE.getMessage(), HttpStatus.CONFLICT);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        ROLE_NOT_FOUND("ROLE_001", "Role not found"),
        ROLE_DUPLICATE("ROLE_002", "Role already exists"),
        ROLE_IN_USE("ROLE_003", "Role in use"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        DUPLICATED,
        NOT_FOUND,
        IN_USE
    }
}
