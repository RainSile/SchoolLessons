package com.javaee.ch08.validate.passwordvalid;


import lombok.Data;
@Data
public class PasswordDTO {

    @ValidPassword
    private String password;
}