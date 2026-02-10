package com.purushotam.ExpenseTracker.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.Validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {UserPasswordValidator.class})
public @interface UserPasswordValidation  {
    String message() default "User password should be having 1 Capital letter, 1 Small letter, 1 digit and minimum length of 8";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
