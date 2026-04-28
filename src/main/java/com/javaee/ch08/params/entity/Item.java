package com.javaee.ch08.params.entity;

import lombok.Data;

@Data
public class Item {
    private String itemName;
    private Integer amount;
    private Integer price;
}
