package com.yuntian.Vo.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.io.Serializable;
import java.util.Collection;
import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AdminLoginVo implements UserDetails, Serializable   {

    private Long adminId;
    private String adminName;
    private String adminPass;
    private String token;

    // 权限列表
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }
    // 密码
    @Override
    public String getPassword() {
        return this.adminPass;
    }
    // 用户名
    @Override
    public String getUsername() {
        return this.adminName;
    }
    // 账号是否过期
    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }
    // 账号是否锁定
    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }
    // 密码是否过期
    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }
    // 账号是否启用
    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
