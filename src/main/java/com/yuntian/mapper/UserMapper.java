package com.yuntian.mapper;

import com.github.pagehelper.Page;
import com.yuntian.Dto.UserPageQueryDto;
import com.yuntian.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {


    Page<User> selectUserList(UserPageQueryDto userPageQueryDto);

    @Select("select * from user where username = #{username}")
    User selectByUsername(String username);

    void insertUser(User user);

    @Select("delete from user where user_id= #{userId}")
    void deleteUser(long userId);

    void updateUser(User user);
    @Select("select * from user where user_id = #{userId}")
    User getByUserId(Long userId);
}
