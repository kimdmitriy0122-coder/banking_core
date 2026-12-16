package org.example.banking_core.domain.validation.annotation;

import jakarta.validation.Constraint;
import org.example.banking_core.domain.validation.UserStatusCheck;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = UserStatusCheck.class)
@Target(value = ElementType.RECORD_COMPONENT)
@Retention(value = RetentionPolicy.RUNTIME)
public @interface UserStatusEnumCheck {
    String message() default "указанное значение не содержится в UserStatus";
}
