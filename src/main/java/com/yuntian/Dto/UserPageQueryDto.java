package com.yuntian.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserPageQueryDto implements Serializable {

    private int page;
    private int pageSize;

    //用户名称
    private String username;

    private String phone;

    private String userEmail;

}
