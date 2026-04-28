package com.javaee.ch08.validate.passwordvalid;



import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPassword {
    String message() default "密码必须包含至少一个小写字母、一个大写字母、一个数字，且长度至少为 7";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}