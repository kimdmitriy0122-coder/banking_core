package org.example.banking_core.domain.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.banking_core.domain.validation.UserTypeUsernameCheckClass;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = UserTypeUsernameCheckClass.class)
@Target(value = ElementType.TYPE)
@Retention(value = RetentionPolicy.RUNTIME)
public @interface UserTypeUsernameCheck {
    String message() default "поля firstName и lastName должны быть заполнены у пользователя" +
            " с типом HUMAN";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
