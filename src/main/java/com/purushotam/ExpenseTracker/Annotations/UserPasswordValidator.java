package com.purushotam.ExpenseTracker.Annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class UserPasswordValidator implements ConstraintValidator<UserPasswordValidation, String> {
    private final String PASSWORD_REGEX =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,20}$";

    private final Pattern PASSWORD_PATTERN =
            Pattern.compile(PASSWORD_REGEX);

    @Override
    public boolean isValid(String passString, ConstraintValidatorContext constraintValidatorContext) {
        if (passString == null) {
            return false;
        }
        return PASSWORD_PATTERN.matcher(passString).matches();
    }
}
