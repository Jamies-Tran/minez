package com.minez.iamservice.rolemanagement.reference.rolescopes.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class RoRoleScopeException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case ROLE_NOT_FOUND -> new ApplicationException(ExceptionCode.ROLE_NOT_FOUND, ExceptionCode.ROLE_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case SCOPE_NOT_FOUND -> new ApplicationException(ExceptionCode.SCOPE_NOT_FOUND, ExceptionCode.SCOPE_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        ROLE_NOT_FOUND("RS_001", "Role not found"),
        SCOPE_NOT_FOUND("RS_002", "Require all scopes exist"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        ROLE_NOT_FOUND,
        SCOPE_NOT_FOUND,;
    }
}
