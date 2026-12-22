package com.minez.iamservice.accountmanagement.accounts.controller.validate;

import com.minez.iamservice.accountmanagement.accounts.controller.model.AccountChangePasswordRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Objects;

public class ValidatePasswordConstraint implements ConstraintValidator<ValidatePassword, AccountChangePasswordRequest> {
    @Override
    public boolean isValid(AccountChangePasswordRequest accountChangePasswordRequest, ConstraintValidatorContext constraintValidatorContext) {
        String newPassword = accountChangePasswordRequest.newPassword();
        String rePassword = accountChangePasswordRequest.rePassword();
        if(Objects.isNull(newPassword) || Objects.isNull(rePassword)){
            return true;
        }
        boolean valid = Objects.equals(newPassword, rePassword);
        if(!valid) {
            constraintValidatorContext
                    .disableDefaultConstraintViolation();
            constraintValidatorContext
                    .buildConstraintViolationWithTemplate(constraintValidatorContext.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("newPassword")
                    .addConstraintViolation();
        }
        return valid;
    }
}
