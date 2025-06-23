package com.yuntian.Vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderVO {
    private Integer orderId;
    private BigDecimal totalAmount;
    private String username;
    private String phone;
    private String userEmail;
    private String address;
    private int status;

}