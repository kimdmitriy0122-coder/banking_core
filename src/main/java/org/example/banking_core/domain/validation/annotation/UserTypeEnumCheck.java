package org.example.banking_core.domain.validation.annotation;

import jakarta.validation.Constraint;
import org.example.banking_core.domain.validation.UserTypeCheck;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value = ElementType.RECORD_COMPONENT)
@Constraint(validatedBy = {UserTypeCheck.class})
@Retention(value = RetentionPolicy.RUNTIME)
public @interface UserTypeEnumCheck {
    String message() default "указанное значение не содержится в UserType";

}
