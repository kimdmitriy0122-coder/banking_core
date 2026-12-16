package org.example.banking_core.domain.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.banking_core.domain.type.UserType;
import org.example.banking_core.domain.validation.annotation.UserTypeUsernameCheck;
import org.example.banking_core.presentation.dto.UserCreateDto;

public class UserTypeUsernameCheckClass implements ConstraintValidator<UserTypeUsernameCheck, UserCreateDto> {

    @Override
    public boolean isValid(UserCreateDto userCreateDto, ConstraintValidatorContext constraintValidatorContext) {

        if(userCreateDto == null || userCreateDto.username() == null || userCreateDto.userType() == null)
            return false;
        else
        return (userCreateDto.userType().equals(UserType.SERVICE) && userCreateDto.username().startsWith("SRV_"))
                || (userCreateDto.userType().equals(UserType.HUMAN)
                && userCreateDto.firstName() != null
                && !userCreateDto.firstName().isBlank()
                && userCreateDto.lastName() != null
                && !userCreateDto.lastName().isBlank()
                && !userCreateDto.username().startsWith("SRV_"))
                ;
    }
}
