package com.yuntian.Vo.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.io.Serializable;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AdminLoginVo implements Serializable {

    private Long adminId;
    private String adminName;
    private String adminPass;
    private String token;

}
