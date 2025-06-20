package com.yuntian.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductPageQueryDto implements Serializable {

    private int page;
    private int pageSize;

    private String productName;
    private String model;
    private String color;
    private BigDecimal price;
    private Integer quantity;
    private String image;
    private Integer productStatus;
    private Integer categoryId;

}
