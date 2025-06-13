package com.yuntian.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long userId;
    private String username;
    private String userpass;
    private String gender;
    private String phone;
    private String userEmail;
    private LocalDateTime registerTime;
    private String level;
    private Integer userStates;

}
