package org.example.banking_core.domain.validation;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.domain.validation.annotation.UserStatusEnumCheck;

public class UserStatusCheck implements ConstraintValidator<UserStatusEnumCheck, String> {

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        for (UserStatus userStatus : UserStatus.values()) {
            if(userStatus.name().equals(s)) return true;
        }
        return false;
    }
}
