package com.javaee.ch08.params.entity;

import lombok.Data;

import java.util.List;

@Data
public class Customer {
    private String name;
    private String email;
    private Address address;
    private List<PhoneNumber> phoneNumbers;
}