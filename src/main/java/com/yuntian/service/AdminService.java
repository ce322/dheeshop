package com.yuntian.service;


import com.yuntian.entity.Admin;
import org.springframework.stereotype.Service;

@Service
public interface AdminService {


    void save(Admin admin);
}
