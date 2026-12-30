package com.minez.iamservice.applicationmanagement.applications.domain.error;

import com.minez.corestarter.advice.ApplicationException;
import com.minez.corestarter.template.ApplicationErrorCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

import java.util.function.Function;

public class ApplicationsException {
    public static ApplicationException exception(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case APPLICATION_NAME_DUPLICATED -> new ApplicationException(ExceptionCode.APPLICATION_NAME_DUPLICATED, ExceptionCode.APPLICATION_NAME_DUPLICATED.getMessage(), HttpStatus.BAD_REQUEST);
            case BASEURL_DUPLICATED -> new ApplicationException(ExceptionCode.BASEURL_DUPLICATED, ExceptionCode.BASEURL_DUPLICATED.getMessage(), HttpStatus.BAD_REQUEST);
            case APPLICATION_NOT_FOUND ->  new ApplicationException(ExceptionCode.APPLICATION_NOT_FOUND, ExceptionCode.APPLICATION_NOT_FOUND.getMessage(), HttpStatus.NOT_FOUND);
            case APPLICATION_IN_USE -> new ApplicationException(ExceptionCode.APPLICATION_IN_USE, ExceptionCode.APPLICATION_IN_USE.getMessage(), HttpStatus.CONFLICT);
        };
    }

    public static ApplicationException exception(ExceptionType exceptionType, ApplicationErrorCode errorCode) {
        return switch (exceptionType) {
            case APPLICATION_NAME_DUPLICATED, BASEURL_DUPLICATED -> new ApplicationException(errorCode, errorCode.getMessage(), HttpStatus.BAD_REQUEST);
            case APPLICATION_NOT_FOUND ->  new ApplicationException(errorCode, errorCode.getMessage(), HttpStatus.NOT_FOUND);
            case APPLICATION_IN_USE ->   new ApplicationException(errorCode, errorCode.getMessage(), HttpStatus.CONFLICT);
        };
    }

    @Getter
    @RequiredArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    enum ExceptionCode implements ApplicationErrorCode {
        APPLICATION_NAME_DUPLICATED("AP_001", "Application name already exists"),
        BASEURL_DUPLICATED("AP_002", "Base url already exists"),
        APPLICATION_NOT_FOUND("AP_003", "Application not found"),
        APPLICATION_IN_USE("AP_004", "Application in used"),;

        String code;
        String message;
    }

    public enum ExceptionType {
        APPLICATION_NAME_DUPLICATED,
        BASEURL_DUPLICATED,
        APPLICATION_NOT_FOUND,
        APPLICATION_IN_USE;
    }
}
