package com.yuntian;
import com.yuntian.entity.User;

import com.yuntian.service.Impl.UserServiceImpl;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Test1 {

    @Autowired
    private UserServiceImpl userService;
    @Test
    void testLogin(){
        User user = new User();
        user.setUsername("zhangsan");
        user.setUserpass("123456");
        userService.login(user);
    }

/*    @Test
    void testSelectUserList(){
        User user = new User();
        user.setUsername("zhang");
        userService.selectUserList(user);
    }

    @Test
    void testSelectAll(){
        User user = new User();
        userService.selectUserList(user);

    }*/

    @Test
    void testRegister(){
        User user = new User();
        user.setUsername("zhaoliu111");
        user.setUserpass("123456");
        userService.register(user);
    }

    @Test
    void testDeleteUser(){
        userService.deleteUser(5);
    }

    @Test
    void testUpdateUser(){
        User user = new User();
        user.setUserId(5L);
        user.setUsername("wangwu");
        user.setUserpass("123456");
        userService.updateUser(user);
    }

}
