package com.yuntian.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Categories {

    private Integer categoryId;
    private String categoryName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
