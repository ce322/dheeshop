package com.yuntian.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPageQueryDto implements Serializable {
    private int page;
    private int pageSize;

    private Integer orderId;
    private LocalDateTime createTime;
    private Integer userId;
    private Integer status;

}
