package com.javaee.ch08.validate;

import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Validated
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping("/get/{productId}")
    public String getProduct(@PathVariable @Min(value = 100, message = "商品 ID 必须大于100") Integer productId) {
        return "商品信息：" + productId;
    }
}