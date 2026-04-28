package com.javaee.ch08.validate.passwordvalid;

import com.javaee.ch08.response.ResultVo;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/pwd")
public class PasswordController {

    @PostMapping("/")
    public ResultVo  setPassword(@Valid @RequestBody PasswordDTO password) {
        return ResultVo.ok(password);
    }
}