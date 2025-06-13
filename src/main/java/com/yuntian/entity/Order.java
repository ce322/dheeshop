package com.yuntian.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Integer orderId;
    private LocalDateTime orderTime;
    private Integer isConfirmed;
    private LocalDateTime confirmTime;
    private Integer isPaid;
    private LocalDateTime paymentTime;
    private Integer isShipped;
    private LocalDateTime shippingTime;

    private Long userId;
    private String orderDetail; // 订单备注
    private Integer addressId; // 收货地址ID
    private String address; // 收货地址

    private BigDecimal totalAmount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 添加订单明细列表
    private List<OrderDetail> orderItems;
}
