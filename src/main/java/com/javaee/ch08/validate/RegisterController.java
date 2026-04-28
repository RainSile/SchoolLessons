package com.javaee.ch08.validate;


import com.javaee.ch08.response.ResultVo;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/val")
@Validated
public class RegisterController {
    @PostMapping("/register")
    public ResultVo<String> registerUser(@Valid @RequestBody UserDTO user) {
        System.out.println(user);
        return ResultVo.ok("用户注册成功：" + user.getUsername());
    }

    // @GetMapping("/product")
    // public String getProduct(@RequestParam @NotNull(message = "商品名称不能为空") String productName,
    //                          @PathVariable @Min(value = 1, message = "商品 ID 必须大于 0") Integer productId) {
    //     return "商品信息：" + productId;
    // }
}