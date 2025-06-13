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
    private LocalDateTime orderTime;
    private BigDecimal totalAmount;
    private Boolean isConfirmed;
    private Boolean isPaid;
    private Boolean isShipped;
    private LocalDateTime paymentTime;
    private LocalDateTime shippingTime;
    private LocalDateTime confirmTime;
    private String username;
    private String phone;
    private String userEmail;
    private String address;

}