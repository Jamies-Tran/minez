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
            case DUPLICATED -> new ApplicationException(ExceptionCode.Role_DUPLICATE, ExceptionCode.Role_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
            case NOT_FOUND -> new ApplicationException(ExceptionCode.Role_NOT_FOUND, ExceptionCode.Role_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        Role_NOT_FOUND("ROLE_001", "Role not found"),
        Role_DUPLICATE("ROLE_002", "Role already exists"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        DUPLICATED,
        NOT_FOUND,
    }
}
