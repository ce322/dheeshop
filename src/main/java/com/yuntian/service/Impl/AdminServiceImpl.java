package com.yuntian.service.Impl;

import com.yuntian.entity.Admin;
import com.yuntian.mapper.AdminMapper;
import com.yuntian.properties.JwtProperties;
import com.yuntian.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AdminServiceImpl  implements AdminService {

    @Autowired
    private AdminMapper adminMapper;



    @Override
    public Admin login(Admin admin) {
        String adminName = admin.getAdminName();
        String adminPass = admin.getAdminPass();

        Admin adminEntity = adminMapper.getByUserName(adminName);

        if (adminEntity == null){
            return null;
        }
        if (!adminEntity.getAdminPass().equals(adminPass)){
            return null;
        }

        return adminEntity;
    }

    @Override
    public void save(Admin admin) {
        Admin admin1 =  adminMapper.getByAdminName(admin.getAdminName());
        if (admin1 != null){
            throw new RuntimeException("用户名已存在");
        }
        admin.setCreateTime(LocalDateTime.now());
        if(admin.getAdminPass() == null){
            //如果密码为空，默认密码为123456
            //todo 密码加密
            admin.setAdminPass("123456");
        }
        adminMapper.insert(admin);
    }
}
