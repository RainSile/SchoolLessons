package com.javaee.ch08.validate.passwordvalid;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class PasswordValidator implements ConstraintValidator<ValidPassword, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // 正则表达式：必须包含至少一个小写字母、一个大写字母、一个数字，且长度至少为 7
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{7,}$";
        return value != null && value.matches(regex);
    }
}