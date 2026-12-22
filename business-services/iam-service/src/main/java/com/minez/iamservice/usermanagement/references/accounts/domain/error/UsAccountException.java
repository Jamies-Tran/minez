package com.minez.iamservice.usermanagement.references.accounts.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class UsAccountException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case USERNAME_DUPLICATED -> new ApplicationException(ExceptionCode.USERNAME_DUPLICATE, ExceptionCode.USERNAME_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        USERNAME_DUPLICATE("AC_001", "Username already exists"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        USERNAME_DUPLICATED,
    }
}
