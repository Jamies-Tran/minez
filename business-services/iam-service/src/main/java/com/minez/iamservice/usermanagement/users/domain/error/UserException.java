package com.minez.iamservice.usermanagement.users.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class UserException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case PHONE_DUPLICATED -> new ApplicationException(ExceptionCode.USER_PHONE_DUPLICATE, ExceptionCode.USER_PHONE_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
            case EMAIL_DUPLICATED -> new ApplicationException(ExceptionCode.USER_EMAIL_DUPLICATE, ExceptionCode.USER_EMAIL_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
            case NOT_FOUND -> new ApplicationException(ExceptionCode.USER_NOT_FOUND, ExceptionCode.USER_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        USER_NOT_FOUND("US_001", "User not found"),
        USER_PHONE_DUPLICATE("US_002", "Phone already exists"),
        USER_EMAIL_DUPLICATE("US_003", "Email already exists"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        PHONE_DUPLICATED,
        EMAIL_DUPLICATED,
        NOT_FOUND,
    }
}
