package com.yuntian.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private Integer productId;
    private String productName;
    private String model;
    private String color;
    private BigDecimal price;
    private Integer quantity;
    private String image;
    private Integer productStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    private Integer categoryId;
}
