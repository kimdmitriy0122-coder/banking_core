package org.example.banking_core.domain.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.banking_core.domain.type.UserType;
import org.example.banking_core.domain.validation.annotation.UserTypeEnumCheck;

public class UserTypeCheck implements ConstraintValidator<UserTypeEnumCheck, String> {

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        for (UserType userType : UserType.values()) {
            if(userType.name().equals(s)) return true;
        }
        return false;
    }
}
