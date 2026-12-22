package com.minez.iamservice.accountmanagement.accounts.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

public class AccountException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case USERNAME_DUPLICATED -> new ApplicationException(ExceptionCode.USERNAME_DUPLICATE, ExceptionCode.USERNAME_DUPLICATE.getMessage(), HttpStatus.BAD_REQUEST);
            case USER_NOT_FOUND ->  new ApplicationException(ExceptionCode.USER_NOT_FOUND, ExceptionCode.USER_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case USER_NOT_VALID -> new  ApplicationException(ExceptionCode.USER_NOT_VALID, ExceptionCode.USER_NOT_VALID.getMessage(), HttpStatus.BAD_REQUEST);
            case ACCOUNT_NOT_FOUND -> new ApplicationException(ExceptionCode.ACCOUNT_NOT_FOUND, ExceptionCode.ACCOUNT_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case OLD_PASSWORD_NOT_VALID -> new ApplicationException(ExceptionCode.OLD_PASSWORD_NOT_VALID, ExceptionCode.OLD_PASSWORD_NOT_VALID.getMessage(), HttpStatus.BAD_REQUEST);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        USERNAME_DUPLICATE("AC_001", "Username already exists"),
        USER_NOT_FOUND("AC_002", "User not found"),
        USER_NOT_VALID("AC_005", "User not valid"),
        ACCOUNT_NOT_FOUND("AC_003", "Account not found"),
        OLD_PASSWORD_NOT_VALID("AC_004", "Old password is not valid"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        USERNAME_DUPLICATED,
        ACCOUNT_NOT_FOUND,
        USER_NOT_FOUND,
        USER_NOT_VALID,
        OLD_PASSWORD_NOT_VALID;
    }
}
