package com.javaee.ch08.params.entity;

import lombok.Data;

import java.util.List;

@Data
public class ProductDTO {
    private String brand;
    private String madeIn;
    private Long code;
    private List<Item> items;
}
