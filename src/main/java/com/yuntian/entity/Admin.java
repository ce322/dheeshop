package com.yuntian.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Admin {

    public Long adminId;
    public String adminName;
    public String adminPass;
    public String gender;
    public String adminPhone;
    public String adminEmail;
    public LocalDateTime createTime;
    public LocalDateTime registerTime;

    private String role; // 新增角色字段：SUPER或NORMAL

}
