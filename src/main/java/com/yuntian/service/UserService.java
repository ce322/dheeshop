package com.yuntian.service;

import com.yuntian.entity.User;

import java.util.List;

public interface UserService {
    /**
     * 登录
     * @param user
     * @return
     */
    User login(User user);

    /**
     * 查询用户列表
     * @param user
     * @return
     */
    List<User> selectUserList(User user);

    /**
     * 注册
     * @param user
     */
    void register(User user);

    /**
     * 删除用户
     * @param userId
     */
    void deleteUser(long userId);

    /**
     * 更新用户
     * @param user
     */
    void updateUser(User user);
}
