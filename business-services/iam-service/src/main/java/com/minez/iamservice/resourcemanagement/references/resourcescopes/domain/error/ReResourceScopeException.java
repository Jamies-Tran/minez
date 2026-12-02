package com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import com.minez.iamservice.resourcemanagement.resources.domain.error.ResourceException;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class ReResourceScopeException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case RESOURCE_NOT_FOUND -> new ApplicationException(ExceptionCode.RESOURCE_NOT_FOUND, ExceptionCode.RESOURCE_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case SCOPE_NOT_FOUND -> new ApplicationException(ExceptionCode.SCOPE_NOT_FOUND, ExceptionCode.SCOPE_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case DUPLICATE -> new ApplicationException(ExceptionCode.DUPLICATE, ExceptionCode.DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        RESOURCE_NOT_FOUND("RS_001", "Resource not found"),
        SCOPE_NOT_FOUND("RS_002", "Scope not found"),
        DUPLICATE("RS_003", "Duplicate resource and scope");

        String code;
        String message;
    }

    public enum ExceptionType {
        SCOPE_NOT_FOUND,
        RESOURCE_NOT_FOUND,
        DUPLICATE;
    }
}
