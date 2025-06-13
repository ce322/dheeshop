package com.yuntian.mapper;


import com.yuntian.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {

    @Select("select * from admin where admin_name = #{adminName}")
    Admin getByUserName(String adminName);


    void insert(Admin admin);

    @Select("select * from admin where admin_name = #{adminName}")
    Admin getByAdminName(String adminName);
}
