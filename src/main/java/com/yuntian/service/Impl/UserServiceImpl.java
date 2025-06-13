package com.yuntian.service.Impl;


import com.yuntian.annotation.Log;
import com.yuntian.entity.User;
import com.yuntian.mapper.UserMapper;
import com.yuntian.service.UserService;
import com.yuntian.util.IdUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    //登录
    @Log(value = "登录", type = "SELECT")
    public User login(User user){
        String username = user.getUsername();
        User user1 =  userMapper.selectByUsername(username);
        if (user1 == null){
            System.out.println("用户名不存在");
        }
        if (user1.getUserStates() == 0){
            System.out.println("账号已被禁用");
        }
        String userpass = user.getUserpass();
        if (!user1.getUserpass().equals(userpass)){
            System.out.println("密码错误");
        }
        return user1;
    }

    //查找  todo 分页
    public List<User> selectUserList(User user){

        return userMapper.selectUserList(user);
    }

    //注册
    public void register(User user){
        String username = user.getUsername();
        if (userMapper.selectByUsername(username) != null){
            throw new RuntimeException("用户名已存在");
        }
        IdUtil id = new IdUtil();
        user.setUserId(id.getRandomId());
        user.setUserStates(1);
        user.setRegisterTime(LocalDateTime.now());
        userMapper.insertUser(user);
    }

    //删除
    public void deleteUser(long userId){
        userMapper.deleteUser(userId);
    }

    //修改
    public void updateUser(User user){

        userMapper.updateUser(user);
    }
}
