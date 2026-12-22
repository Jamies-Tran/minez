package com.minez.iamservice.accountmanagement.accounts.controller.validate;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidatePasswordConstraint.class)
public @interface ValidatePassword {
    String message() default "New password and re password must be same";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
