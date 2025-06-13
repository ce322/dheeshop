package com.yuntian.mapper;

import com.yuntian.entity.User;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserMapper {


    List<User> selectUserList(User user);

    @Select("select * from user where username = #{username}")
    User selectByUsername(String username);

    void insertUser(User user);

    @Select("delete from user where user_id= #{userId}")
    void deleteUser(long userId);

    void updateUser(User user);
}
