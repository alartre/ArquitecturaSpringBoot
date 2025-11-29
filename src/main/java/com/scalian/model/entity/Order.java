package com.scalian.model.entity;

import lombok.Data;

@Data
public class Order {

    private Long id;
    private String customerEmail;
    private String status; // CREATED, PAID, SHIPPED...
}